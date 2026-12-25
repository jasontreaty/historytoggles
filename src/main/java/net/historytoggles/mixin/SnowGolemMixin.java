package net.historytoggles.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.function.BiConsumer;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SnowGolem.class)
public abstract class SnowGolemMixin {
	@WrapOperation(method = "shear", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/golem/SnowGolem;dropFromShearingLootTable(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/world/item/ItemInstance;Ljava/util/function/BiConsumer;)V"))
	private void historytoggles$noPumpkin(SnowGolem golem, ServerLevel level, ResourceKey<LootTable> table, ItemInstance tool,
			BiConsumer<ServerLevel, ItemStack> consumer, Operation<Void> original) {
		if (!WorldToggles.isOld(Toggles.SHEARED_GOLEM_NO_PUMPKIN)) {
			original.call(golem, level, table, tool, consumer);
		}
	}
}
