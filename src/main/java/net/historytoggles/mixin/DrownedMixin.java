package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Drowned.class)
public abstract class DrownedMixin {
	@Inject(method = "checkDrownedSpawnRules", at = @At("HEAD"), cancellable = true)
	private static void historytoggles$noRiverDrowned(EntityType<Drowned> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random, CallbackInfoReturnable<Boolean> cir) {
		if (!EntitySpawnReason.isSpawner(reason) && reason != EntitySpawnReason.REINFORCEMENT
			&& WorldToggles.isOld(Toggles.NO_RIVER_DROWNED) && level.getBiome(pos).is(BiomeTags.MORE_FREQUENT_DROWNED_SPAWNS)) {
			cir.setReturnValue(false);
		}
	}
}
