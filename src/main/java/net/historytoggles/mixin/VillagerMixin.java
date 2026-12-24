package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.util.SpawnUtil;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.StainedGlassBlock;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Villager.class)
public abstract class VillagerMixin {
	private static final SpawnUtil.Strategy HISTORYTOGGLES$OLD_GOLEM = (level, pos, blockState, abovePos, aboveState) -> {
		boolean oldAllowed = blockState.getBlock() instanceof LeavesBlock || blockState.getBlock() instanceof StainedGlassBlock
			|| blockState.is(Blocks.GLASS) || blockState.is(Blocks.TINTED_GLASS) || blockState.is(Blocks.SEA_LANTERN);
		if (oldAllowed) {
			return aboveState.isAir() || aboveState.liquid();
		}
		return SpawnUtil.Strategy.LEGACY_IRON_GOLEM.canSpawnOn(level, pos, blockState, abovePos, aboveState);
	};

	@Redirect(method = "spawnGolemIfNeeded", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC,
		target = "Lnet/minecraft/util/SpawnUtil$Strategy;LEGACY_IRON_GOLEM:Lnet/minecraft/util/SpawnUtil$Strategy;"))
	private SpawnUtil.Strategy historytoggles$oldGolemSpots() {
		return WorldToggles.isOld(Toggles.GOLEMS_ON_GLASS_AND_LEAVES) ? HISTORYTOGGLES$OLD_GOLEM : SpawnUtil.Strategy.LEGACY_IRON_GOLEM;
	}
}
