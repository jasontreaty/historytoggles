package net.historytoggles.mixin;

import java.util.List;
import net.historytoggles.Toggles;
import net.historytoggles.WorldToggles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin {
	@Redirect(method = "preRemoveSideEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;getRecipesToAwardAndPopExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;)Ljava/util/List;"))
	private List<?> historytoggles$noXp(AbstractFurnaceBlockEntity furnace, ServerLevel level, Vec3 pos) {
		if (WorldToggles.isOld(Toggles.FURNACE_BREAK_NO_XP)) {
			return List.of();
		}
		return furnace.getRecipesToAwardAndPopExperience(level, pos);
	}
}
