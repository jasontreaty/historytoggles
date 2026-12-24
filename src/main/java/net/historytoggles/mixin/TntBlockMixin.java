package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TntBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TntBlock.class)
public abstract class TntBlockMixin {
	@Inject(method = "wasExploded", at = @At("HEAD"), cancellable = true)
	private void historytoggles$dropInstead(ServerLevel level, BlockPos pos, Explosion explosion, CallbackInfo ci) {
		if (WorldToggles.isOld(Toggles.EXPLODED_TNT_DROPS)) {
			Block.popResource(level, pos, new ItemStack(Items.TNT));
			ci.cancel();
		}
	}
}
