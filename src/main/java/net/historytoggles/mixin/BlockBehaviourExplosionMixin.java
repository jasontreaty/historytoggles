package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourExplosionMixin {
	@ModifyVariable(method = "onExplosionHit", at = @At("STORE"), ordinal = 0)
	private boolean historytoggles$noXp(boolean dropXp) {
		return dropXp && !WorldToggles.isOld(Toggles.EXPLODED_ORES_NO_XP);
	}
}
