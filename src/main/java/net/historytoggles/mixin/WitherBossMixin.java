package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WitherBoss.class)
public abstract class WitherBossMixin {
	@Inject(method = "canDestroy", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$breakPortals(BlockState state, CallbackInfoReturnable<Boolean> cir) {
		if ((state.is(Blocks.END_PORTAL_FRAME) || state.is(Blocks.END_PORTAL)) && WorldToggles.isOld(Toggles.WITHER_BREAKS_PORTALS)) {
			cir.setReturnValue(true);
		} else if ((state.is(Blocks.STRUCTURE_BLOCK) || state.is(Blocks.STRUCTURE_VOID)) && WorldToggles.isOld(Toggles.WITHER_BREAKS_STRUCTURE_BLOCKS)) {
			cir.setReturnValue(true);
		} else if ((state.is(Blocks.PISTON_HEAD) || state.is(Blocks.END_GATEWAY)) && WorldToggles.isOld(Toggles.WITHER_BREAKS_PISTON_HEADS)) {
			cir.setReturnValue(true);
		}
	}

	/** The spawn explosion counted as TNT, which ignores mobGriefing. */
	@ModifyArg(method = "customServerAiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;explode(Lnet/minecraft/world/entity/Entity;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)V"), index = 6)
	private Level.ExplosionInteraction historytoggles$spawnExplosion(Level.ExplosionInteraction interaction) {
		return WorldToggles.isOld(Toggles.WITHER_SPAWN_GRIEFS) ? Level.ExplosionInteraction.TNT : interaction;
	}

	@org.spongepowered.asm.mixin.injection.Inject(method = "addEffect", at = @org.spongepowered.asm.mixin.injection.At("HEAD"), cancellable = true)
	private void historytoggles$effects(net.minecraft.world.effect.MobEffectInstance effect, net.minecraft.world.entity.Entity source,
			org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir) {
		net.minecraft.world.entity.boss.wither.WitherBoss self = (net.minecraft.world.entity.boss.wither.WitherBoss) (Object) this;
		if (net.historytoggles.WorldToggles.isOld(net.historytoggles.Toggles.WITHER_TAKES_EFFECTS) && self.canBeAffected(effect)) {
			self.forceAddEffect(effect, source);
			cir.setReturnValue(true);
		}
	}
}
