package net.historytoggles.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.historytoggles.PendingSelection;
import net.historytoggles.Toggle;
import net.historytoggles.ToggleRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.jspecify.annotations.Nullable;

/**
 * The History Toggles menu on the world creation screen.
 * Default view: the playable changes, with the preset ticked. Advanced view: every change from the bug sheet, searchable.
 */
public class HistoryTogglesScreen extends Screen {
	private static final Component TITLE = Component.literal("History Toggles");
	private static final Component SEARCH_HINT = Component.literal("Search changes, versions or bug numbers").withStyle(EditBox.SEARCH_HINT_STYLE);
	private final Screen parent;
	private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this, 12 + 9 + 4 + 20 + 4 + 15, 33);
	private boolean advanced = false;
	private String filter = "";
	private @Nullable ToggleList list;
	private @Nullable StringWidget countLabel;

	public HistoryTogglesScreen(Screen parent) {
		super(TITLE);
		this.parent = parent;
	}

	@Override
	protected void init() {
		LinearLayout header = this.layout.addToHeader(LinearLayout.vertical().spacing(4));
		header.defaultCellSetting().alignHorizontallyCenter();
		header.addChild(new StringWidget(TITLE, this.font));
		LinearLayout row = header.addChild(LinearLayout.horizontal().spacing(8));
		row.addChild(CycleButton.booleanBuilder(Component.literal("Advanced: build from the start"), Component.literal("Default: all fixes on"), this.advanced)
			.create(0, 0, 180, 20, Component.literal("View"), (button, value) -> {
				this.advanced = value;
				// Advanced starts from the oldest game: only the first update's fixes are on, and you add updates from there.
				if (value) {
					PendingSelection.set(ToggleRegistry.firstUpdateIds());
				} else {
					PendingSelection.reset();
				}
				this.refresh();
			}));
		this.countLabel = row.addChild(new StringWidget(150, 20, Component.empty(), this.font));
		EditBox search = header.addChild(new EditBox(this.font, 240, 15, SEARCH_HINT));
		search.setHint(SEARCH_HINT);
		search.setValue(this.filter);
		search.setResponder(value -> {
			this.filter = value;
			this.refresh();
		});
		this.list = this.layout.addToContents(new ToggleList());
		LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
		footer.addChild(Button.builder(Component.literal("Reset"), b -> {
			if (this.advanced) {
				PendingSelection.set(ToggleRegistry.firstUpdateIds());
			} else {
				PendingSelection.reset();
			}
			this.refresh();
		}).build());
		footer.addChild(Button.builder(CommonComponents.GUI_DONE, b -> this.onClose()).build());
		this.layout.visitWidgets(this::addRenderableWidget);
		this.refresh();
		this.repositionElements();
	}

	private void refresh() {
		if (this.list != null) {
			this.list.populate();
			this.list.syncButtons();
			this.list.setScrollAmount(0.0);
		}
		this.updateCount();
	}

	private void updateCount() {
		if (this.countLabel != null) {
			long playable = ToggleRegistry.all().stream().filter(Toggle::implemented).count();
			this.countLabel.setMessage(Component.literal(PendingSelection.current().size() + " of " + playable + " fixes on")
				.withStyle(ChatFormatting.GRAY));
		}
	}

	@Override
	protected void repositionElements() {
		this.layout.arrangeElements();
		if (this.list != null) {
			this.list.updateSize(this.width, this.layout);
		}
	}

	@Override
	public void onClose() {
		this.minecraft.gui.setScreen(this.parent);
	}

	private boolean matches(Toggle t) {
		if (this.filter.isBlank()) {
			return true;
		}
		String f = this.filter.toLowerCase(Locale.ROOT);
		return t.name().toLowerCase(Locale.ROOT).contains(f)
			|| t.category().toLowerCase(Locale.ROOT).contains(f)
			|| t.patchedIn().toLowerCase(Locale.ROOT).contains(f)
			|| t.bugs().toLowerCase(Locale.ROOT).contains(f);
	}

	class ToggleList extends ContainerObjectSelectionList<Row> {
		ToggleList() {
			super(Minecraft.getInstance(), HistoryTogglesScreen.this.width, HistoryTogglesScreen.this.layout.getContentHeight(),
				HistoryTogglesScreen.this.layout.getHeaderHeight(), 24);
		}

		void populate() {
			this.clearEntries();
			if (!HistoryTogglesScreen.this.advanced) {
				for (Toggle t : ToggleRegistry.all()) {
					if (t.implemented() && HistoryTogglesScreen.this.matches(t)) {
						this.addEntry(new ToggleEntry(t));
					}
				}
				return;
			}
			List<Toggle> all = ToggleRegistry.all();
			for (String update : ToggleRegistry.updates()) {
				List<Toggle> inUpdate = new ArrayList<>();
				for (Toggle t : all) {
					if (t.update().equals(update) && HistoryTogglesScreen.this.matches(t)) {
						inUpdate.add(t);
					}
				}
				if (inUpdate.isEmpty()) {
					continue;
				}
				this.addEntry(new UpdateHeader(update, inUpdate));
				for (Toggle t : inUpdate) {
					this.addEntry(new ToggleEntry(t));
				}
			}
		}

		void syncButtons() {
			for (Row row : this.children()) {
				row.sync();
			}
		}

		@Override
		public int getRowWidth() {
			return Math.min(this.width - 40, 420);
		}

		@Override
		public void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
			super.extractWidgetRenderState(graphics);
			Row hovered = this.getHovered();
			if (hovered instanceof ToggleEntry entry) {
				graphics.setTooltipForNextFrame(entry.tooltip, graphics.mouseX(), graphics.mouseY());
			}
		}
	}

	abstract static class Row extends ContainerObjectSelectionList.Entry<Row> {
		void sync() {
		}
	}

	class UpdateHeader extends Row {
		private final Component label;
		private final Button allOn;
		private final Button allOff;

		UpdateHeader(String update, List<Toggle> toggles) {
			long playable = toggles.stream().filter(Toggle::implemented).count();
			this.label = Component.literal(update).withStyle(ChatFormatting.BOLD, ChatFormatting.YELLOW)
				.append(Component.literal("  " + playable + " of " + toggles.size() + " playable").withStyle(ChatFormatting.GRAY));
			this.allOn = Button.builder(Component.literal("All on"), b -> this.setAll(toggles, true)).width(50).build();
			this.allOff = Button.builder(Component.literal("All off"), b -> this.setAll(toggles, false)).width(50).build();
			this.allOn.active = playable > 0;
			this.allOff.active = playable > 0;
		}

		private void setAll(List<Toggle> toggles, boolean on) {
			for (Toggle t : toggles) {
				if (t.implemented()) {
					if (on) {
						PendingSelection.current().add(t.id());
					} else {
						PendingSelection.current().remove(t.id());
					}
				}
			}
			if (HistoryTogglesScreen.this.list != null) {
				HistoryTogglesScreen.this.list.syncButtons();
			}
			HistoryTogglesScreen.this.updateCount();
		}

		@Override
		public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
			graphics.text(HistoryTogglesScreen.this.font, this.label.getVisualOrderText(), this.getContentX(), this.getContentY() + 6, -1);
			this.allOff.setX(this.getContentRight() - 50);
			this.allOff.setY(this.getContentY());
			this.allOn.setX(this.getContentRight() - 104);
			this.allOn.setY(this.getContentY());
			this.allOn.extractRenderState(graphics);
			this.allOff.extractRenderState(graphics);
		}

		@Override
		public List<? extends GuiEventListener> children() {
			return List.<AbstractWidget>of(this.allOn, this.allOff);
		}

		@Override
		public List<? extends NarratableEntry> narratables() {
			return List.<AbstractWidget>of(this.allOn, this.allOff);
		}
	}

	class ToggleEntry extends Row {
		private final Toggle toggle;
		private final CycleButton<Boolean> button;
		private final List<FormattedCharSequence> tooltip;
		private final Component name;
		private final Component detail;

		ToggleEntry(Toggle toggle) {
			this.toggle = toggle;
			Set<String> selection = PendingSelection.current();
			this.name = Component.literal(toggle.name()).withStyle(toggle.implemented() ? ChatFormatting.WHITE : ChatFormatting.GRAY);
			String detailText = toggle.category() + (toggle.patchedIn().isBlank() ? "" : " · fixed in " + toggle.patchedIn())
				+ (toggle.implemented() ? "" : " · not built yet");
			this.detail = Component.literal(detailText).withStyle(ChatFormatting.DARK_GRAY);
			this.button = CycleButton.onOffBuilder(selection.contains(toggle.id()) || !toggle.implemented())
				.displayOnlyValue()
				.create(0, 0, 44, 20, this.name, (b, value) -> {
					if (value) {
						PendingSelection.current().add(toggle.id());
					} else {
						PendingSelection.current().remove(toggle.id());
					}
					HistoryTogglesScreen.this.updateCount();
				});
			this.button.active = toggle.implemented();
			List<FormattedCharSequence> lines = new ArrayList<>();
			lines.add(Component.literal(toggle.name()).withStyle(ChatFormatting.YELLOW).getVisualOrderText());
			lines.add(Component.literal("On: the fix is applied, as in today's game.").withStyle(ChatFormatting.GREEN).getVisualOrderText());
			lines.add(Component.literal("Off brings back the old behavior:").withStyle(ChatFormatting.GOLD).getVisualOrderText());
			lines.addAll(HistoryTogglesScreen.this.font.split(Component.literal(toggle.description()), 220));
			if (!toggle.bugs().isBlank()) {
				lines.add(Component.literal(toggle.bugs()).withStyle(ChatFormatting.GRAY).getVisualOrderText());
			}
			if (!toggle.implemented()) {
				lines.add(Component.literal("Always on for now: the old behavior isn't coded yet.").withStyle(ChatFormatting.RED).getVisualOrderText());
				if (!toggle.note().isBlank()) {
					lines.addAll(HistoryTogglesScreen.this.font.split(Component.literal(toggle.note()).withStyle(ChatFormatting.GRAY), 220));
				}
			}
			this.tooltip = lines;
		}

		@Override
		void sync() {
			boolean on = PendingSelection.current().contains(this.toggle.id()) || !this.toggle.implemented();
			if (this.button.getValue() != on) {
				this.button.setValue(on);
			}
		}

		@Override
		public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
			int x = this.getContentX();
			int y = this.getContentY();
			int textWidth = this.getContentWidth() - 52;
			var font = HistoryTogglesScreen.this.font;
			List<FormattedCharSequence> nameLines = font.split(this.name, textWidth);
			List<FormattedCharSequence> detailLines = font.split(this.detail, textWidth);
			if (!nameLines.isEmpty()) {
				graphics.text(font, nameLines.get(0), x, y, -1);
			}
			if (!detailLines.isEmpty()) {
				graphics.text(font, detailLines.get(0), x, y + 10, -1);
			}
			this.button.setX(this.getContentRight() - 45);
			this.button.setY(y);
			this.button.extractRenderState(graphics);
		}

		@Override
		public List<? extends GuiEventListener> children() {
			return List.<AbstractWidget>of(this.button);
		}

		@Override
		public List<? extends NarratableEntry> narratables() {
			return List.<AbstractWidget>of(this.button);
		}
	}
}
