package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnderDragon.class)
public abstract class EnderDragonMixin {
	@Redirect(method = "checkWalls", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$ignoreGriefing(GameRules rules, GameRule<?> rule) {
		if (rule == GameRules.MOB_GRIEFING && WorldToggles.isOld(Toggles.DRAGON_IGNORES_GRIEFING)) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}

	@Redirect(method = "checkWalls", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z"))
	private boolean historytoggles$breakPortals(BlockState state, TagKey<Block> tag) {
		if (tag == BlockTags.DRAGON_IMMUNE && (state.is(Blocks.END_PORTAL) || state.is(Blocks.END_GATEWAY)) && WorldToggles.isOld(Toggles.DRAGON_BREAKS_PORTALS)) {
			return false;
		}
		return state.is(tag);
	}
}
