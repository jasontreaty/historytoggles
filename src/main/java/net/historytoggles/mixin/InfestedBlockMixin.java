package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.level.block.InfestedBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InfestedBlock.class)
public abstract class InfestedBlockMixin {
	@Inject(method = "spawnInfestation", at = @At("TAIL"))
	private void historytoggles$secondSilverfish(ServerLevel level, BlockPos pos, CallbackInfo ci) {
		if (WorldToggles.isOld(Toggles.TWO_SILVERFISH)) {
			Silverfish extra = EntityTypes.SILVERFISH.create(level, EntitySpawnReason.TRIGGERED);
			if (extra != null) {
				extra.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0F, 0.0F);
				level.addFreshEntity(extra);
				extra.spawnAnim();
			}
		}
	}
}
