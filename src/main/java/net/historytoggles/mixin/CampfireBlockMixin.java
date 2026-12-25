package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CampfireBlock.class)
public abstract class CampfireBlockMixin {
	@Inject(method = "onProjectileHit", at = @At("HEAD"), cancellable = true)
	private void historytoggles$wetCampfire(Level level, BlockState state, BlockHitResult hit, Projectile projectile, CallbackInfo ci) {
		BlockPos pos = hit.getBlockPos();
		if (level instanceof ServerLevel serverLevel && state.getValue(BlockStateProperties.WATERLOGGED) && !state.getValue(BlockStateProperties.LIT)
				&& projectile.isOnFire() && projectile.mayInteract(serverLevel, pos) && WorldToggles.isOld(Toggles.ARROWS_LIGHT_WET_CAMPFIRES)) {
			level.setBlock(pos, state.setValue(BlockStateProperties.LIT, true), 11);
			ci.cancel();
		}
	}
}
