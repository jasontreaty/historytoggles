package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Player.class)
public abstract class PlayerDestroySpeedMixin {
	@ModifyVariable(method = "getDestroySpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffectUtil;hasDigSpeed(Lnet/minecraft/world/entity/LivingEntity;)Z"), ordinal = 0)
	private float historytoggles$efficiencyEverywhere(float speed, BlockState state) {
		Player self = (Player) (Object) this;
		if (self.getInventory().getSelectedItem().getDestroySpeed(state) <= 1.0F && WorldToggles.isOld(Toggles.EFFICIENCY_ON_ANY_BLOCK)) {
			return speed + (float) self.getAttributeValue(Attributes.MINING_EFFICIENCY);
		}
		return speed;
	}
}
