package moriyashiine.inferno.mixin.shiningoak;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import moriyashiine.inferno.common.init.InfernoEntityTypes;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalFluidTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBoat.class)
public abstract class AbstractBoatMixin extends VehicleEntity {
	public AbstractBoatMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@ModifyExpressionValue(method = {"getWaterLevelAbove", "checkInWater", "isUnderwater", "checkFallDamage"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;"))
	private FluidState inferno$shiningOak(FluidState original) {
		if (isShiningOak() && original.is(ConventionalFluidTags.LAVA)) {
			return Fluids.WATER.defaultFluidState()
					.setValue(FlowingFluid.SOURCE, original.getValue(FlowingFluid.SOURCE))
					.setValue(FlowingFluid.LEVEL, original.getValue(FlowingFluid.LEVEL));
		}
		return original;
	}

	@ModifyReturnValue(method = "getPaddleSound", at = @At("RETURN"))
	private SoundEvent inferno$shiningOak(SoundEvent original) {
		if (isShiningOak() && isInLava()) {
			return SoundEvents.BOAT_PADDLE_LAND;
		}
		return original;
	}

	@Inject(method = "controlBoat", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;addDeltaMovement(DDD)V", shift = At.Shift.AFTER))
	private void inferno$shiningOak(CallbackInfo ci) {
		if (isShiningOak() && isInLava()) {
			setDeltaMovement(getDeltaMovement().scale(0.75));
		}
	}

	@Unique
	private boolean isShiningOak() {
		return getType() == InfernoEntityTypes.SHINING_OAK_RAFT || getType() == InfernoEntityTypes.SHINING_OAK_CHEST_RAFT;
	}
}
