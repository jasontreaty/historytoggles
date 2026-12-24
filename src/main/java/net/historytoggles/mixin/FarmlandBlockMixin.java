package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FarmlandBlock.class)
public abstract class FarmlandBlockMixin {
	@Inject(method = "fallOn", at = @At("HEAD"))
	private void historytoggles$itemsTrample(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance, CallbackInfo ci) {
		if (entity instanceof ItemEntity && level instanceof ServerLevel serverLevel && WorldToggles.isOld(Toggles.ITEMS_TRAMPLE_FARMLAND)
			&& level.getRandom().nextFloat() < fallDistance - 0.5 && serverLevel.getGameRules().get(GameRules.MOB_GRIEFING)) {
			((FarmlandBlock) (Object) this).turnToBaseBlock(entity, state, level, pos);
		}
	}
}
