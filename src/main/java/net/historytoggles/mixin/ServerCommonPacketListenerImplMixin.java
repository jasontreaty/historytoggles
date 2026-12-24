package net.historytoggles.mixin;

import net.historytoggles.HistoryToggles;
import net.historytoggles.Toggles;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Before 1.19 a stack overflow while handling a player's action was logged and swallowed; the player stayed connected. */
@Mixin(ServerCommonPacketListenerImpl.class)
public abstract class ServerCommonPacketListenerImplMixin {
	@Inject(method = "onPacketError", at = @At("HEAD"), cancellable = true)
	private void historytoggles$suppress(Packet<?> packet, Exception e, CallbackInfo ci) {
		if (!Toggles.suppressionOn()) {
			return;
		}
		for (Throwable t = e; t != null; t = t.getCause()) {
			if (t instanceof StackOverflowError) {
				HistoryToggles.LOGGER.info("Update suppressed while handling {}", packet.type());
				ci.cancel();
				return;
			}
		}
	}
}
