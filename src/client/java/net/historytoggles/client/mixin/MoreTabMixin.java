package net.historytoggles.client.mixin;

import net.historytoggles.client.HistoryTogglesScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adds a "History Toggles..." button under Game Rules, Experiments and Data Packs on the More tab. */
@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$MoreTab")
public abstract class MoreTabMixin extends GridLayoutTab {
	@Inject(method = "<init>", at = @At("TAIL"))
	private void historytoggles$addButton(CallbackInfo ci) {
		this.layout.addChild(Button.builder(Component.literal("History Toggles..."), b -> {
			Minecraft mc = Minecraft.getInstance();
			mc.gui.setScreen(new HistoryTogglesScreen(mc.gui.screen()));
		}).width(210).build(), 3, 0);
	}
}
