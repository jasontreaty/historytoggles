package net.historytoggles.mixin;

import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wolf.class)
public abstract class WolfMixin {
	@Inject(method = "wantsToAttack", at = @At("RETURN"), cancellable = true)
	private void historytoggles$attackHorses(LivingEntity target, LivingEntity owner, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && target instanceof AbstractHorse horse && horse.isTamed() && WorldToggles.isOld(Toggles.WOLVES_ATTACK_HORSES)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "canBeLeashed", at = @At("HEAD"), cancellable = true)
	private void historytoggles$leashAngry(CallbackInfoReturnable<Boolean> cir) {
		if (WorldToggles.isOld(Toggles.LEASH_ANGRY_WOLVES)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "wantsToAttack", at = @At("RETURN"), cancellable = true)
	private void historytoggles$tamedCats(net.minecraft.world.entity.LivingEntity target, net.minecraft.world.entity.LivingEntity owner, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && target instanceof net.minecraft.world.entity.animal.feline.Cat && WorldToggles.isOld(Toggles.WOLVES_ATTACK_TAMED_CATS)) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
	private void historytoggles$wildBreedFeed(net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand,
			CallbackInfoReturnable<net.minecraft.world.InteractionResult> cir) {
		Wolf self = (Wolf) (Object) this;
		net.minecraft.world.item.ItemStack stack = player.getItemInHand(hand);
		if (!self.isTame() && !self.isAngry() && self.isFood(stack) && self.getAge() == 0 && self.canFallInLove()
				&& player instanceof net.minecraft.server.level.ServerPlayer serverPlayer && WorldToggles.isOld(Toggles.WILD_WOLF_BREEDING)) {
			stack.consume(1, player);
			self.setInLove(serverPlayer);
			cir.setReturnValue(net.minecraft.world.InteractionResult.SUCCESS_SERVER);
		}
	}

	@Inject(method = "canMate", at = @At("HEAD"), cancellable = true)
	private void historytoggles$wildMate(net.minecraft.world.entity.animal.Animal partner, CallbackInfoReturnable<Boolean> cir) {
		Wolf self = (Wolf) (Object) this;
		if (partner != self && !self.isTame() && partner instanceof Wolf other && !other.isTame() && WorldToggles.isOld(Toggles.WILD_WOLF_BREEDING)) {
			cir.setReturnValue(self.isInLove() && other.isInLove());
		}
	}
}
