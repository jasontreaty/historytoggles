package net.historytoggles.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerPeacefulMixin {
	@WrapOperation(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;scalesWithDifficulty()Z"))
	private boolean historytoggles$skeletonArrows(DamageSource source, Operation<Boolean> original) {
		Player self = (Player) (Object) this;
		if (self.level() instanceof ServerLevel level && level.getDifficulty() == Difficulty.PEACEFUL && source.is(DamageTypeTags.IS_PROJECTILE)
				&& source.getEntity() instanceof AbstractSkeleton && WorldToggles.isOld(Toggles.PEACEFUL_SKELETON_ARROWS)) {
			return false;
		}
		return original.call(source);
	}
}
