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

	@Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
	private void historytoggles$noFireChargeLighting(ItemStack stack, net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.Level level,
			BlockPos pos, net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand, net.minecraft.world.phys.BlockHitResult hit,
			org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<net.minecraft.world.InteractionResult> cir) {
		if (stack.is(Items.FIRE_CHARGE) && WorldToggles.isOld(Toggles.FIRE_CHARGES_DONT_LIGHT_TNT)) {
			cir.setReturnValue(net.minecraft.world.InteractionResult.TRY_WITH_EMPTY_HAND);
		}
	}

	@org.spongepowered.asm.mixin.injection.Redirect(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
	private void historytoggles$freeLighting(ItemStack stack, int amount, net.minecraft.world.entity.LivingEntity user, net.minecraft.world.entity.EquipmentSlot slot) {
		if (!WorldToggles.isOld(Toggles.TNT_LIGHTING_FREE)) {
			stack.hurtAndBreak(amount, user, slot);
		}
	}

	@Inject(method = "onProjectileHit", at = @At("HEAD"), cancellable = true)
	private void historytoggles$noTopHits(net.minecraft.world.level.Level level, net.minecraft.world.level.block.state.BlockState state,
			net.minecraft.world.phys.BlockHitResult hit, net.minecraft.world.entity.projectile.Projectile projectile, CallbackInfo ci) {
		if (hit.getDirection() == net.minecraft.core.Direction.UP && WorldToggles.isOld(Toggles.NO_TNT_FROM_ABOVE_ARROWS)) {
			ci.cancel();
		}
	}
}
