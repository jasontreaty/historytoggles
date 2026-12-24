package net.historytoggles.mixin;

import java.lang.reflect.Method;
import net.historytoggles.Toggles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.redstone.CollectingNeighborUpdater;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Before 22w11a (1.19) neighbor updates ran instantly and recursively, so a long enough chain overflowed the stack.
 * With suppression on, each update runs right away instead of being queued.
 */
@Mixin(CollectingNeighborUpdater.class)
public abstract class CollectingNeighborUpdaterMixin {
	@Shadow
	@Final
	private Level level;

	@Inject(method = "addAndRun", at = @At("HEAD"), cancellable = true)
	private void historytoggles$instantUpdates(BlockPos pos, @Coerce Object update, CallbackInfo ci) {
		if (Toggles.suppressionOn()) {
			ci.cancel();
			Method runNext = historytoggles$runNext(update.getClass());
			try {
				while ((Boolean) runNext.invoke(update, this.level)) {
					// keep going, like the old recursive updater
				}
			} catch (java.lang.reflect.InvocationTargetException e) {
				Throwable cause = e.getCause();
				if (cause instanceof RuntimeException re) {
					throw re;
				}
				if (cause instanceof Error err) {
					throw err;
				}
				throw new RuntimeException(cause);
			} catch (IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
	}

	private static final java.util.Map<Class<?>, Method> HISTORYTOGGLES$METHODS = new java.util.concurrent.ConcurrentHashMap<>();

	private static Method historytoggles$runNext(Class<?> type) {
		return HISTORYTOGGLES$METHODS.computeIfAbsent(type, t -> {
			try {
				Method m = t.getDeclaredMethod("runNext", Level.class);
				m.setAccessible(true);
				return m;
			} catch (NoSuchMethodException e) {
				throw new RuntimeException(e);
			}
		});
	}
}
