package net.historytoggles.mixin;

import java.util.Optional;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Inject(method = "applyItemBlocking", at = @At("HEAD"), cancellable = true)
	private void historytoggles$oldShieldGaps(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Optional<Float>> cir) {
		Entity direct = source.getDirectEntity();
		if (direct instanceof PrimedTnt && WorldToggles.isOld(Toggles.SHIELDS_IGNORE_TNT)) {
			cir.setReturnValue(Optional.empty());
		} else if ((direct instanceof EndCrystal || direct instanceof LargeFireball || source.is(DamageTypes.BAD_RESPAWN_POINT))
			&& WorldToggles.isOld(Toggles.SHIELDS_IGNORE_OTHER_EXPLOSIONS)) {
			cir.setReturnValue(Optional.empty());
		}
	}

	/** Before 1.3.2 a 4-block fall did no damage, so falls counted one block shorter. */
	@Inject(method = "calculateFallPower", at = @At("RETURN"), cancellable = true)
	private void historytoggles$safeFourBlockFalls(double fallDistance, CallbackInfoReturnable<Double> cir) {
		if ((Object) this instanceof Player && WorldToggles.isOld(Toggles.SAFE_FOUR_BLOCK_FALLS)) {
			cir.setReturnValue(cir.getReturnValueD() - 1.0);
		}
		LivingEntity self = (LivingEntity) (Object) this;
		net.minecraft.world.effect.MobEffectInstance jump = self.getEffect(net.minecraft.world.effect.MobEffects.JUMP_BOOST);
		if (jump != null && WorldToggles.isOld(Toggles.JUMP_BOOST_NO_FALL_HELP)) {
			cir.setReturnValue(cir.getReturnValueD() + jump.getAmplifier() + 1.0);
		}
	}

	@org.spongepowered.asm.mixin.injection.Redirect(method = "checkTotemDeathProtection", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V", ordinal = 0))
	private void historytoggles$keepTotem(net.minecraft.world.item.ItemStack stack, int amount) {
		if (!WorldToggles.isOld(Toggles.TOTEM_NOT_USED_UP)) {
			stack.shrink(amount);
		}
	}

	@org.spongepowered.asm.mixin.injection.Redirect(method = "dropExperience", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object historytoggles$xpIgnoresLootRule(net.minecraft.world.level.gamerules.GameRules rules, net.minecraft.world.level.gamerules.GameRule<?> rule) {
		if (rule == net.minecraft.world.level.gamerules.GameRules.MOB_DROPS && WorldToggles.isOld(Toggles.XP_IGNORES_MOB_LOOT_RULE)) {
			return Boolean.TRUE;
		}
		return rules.get(rule);
	}

	@org.spongepowered.asm.mixin.injection.Redirect(method = "baseTick", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/player/Abilities;invulnerable:Z"))
	private boolean historytoggles$creativeDrowns(net.minecraft.world.entity.player.Abilities abilities) {
		return abilities.invulnerable && !WorldToggles.isOld(Toggles.CREATIVE_DROWNING);
	}
}
