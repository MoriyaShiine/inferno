package moriyashiine.inferno.mixin.smokyfog.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import moriyashiine.inferno.client.event.SmokyFogEvent;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.util.Mth;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AtmosphericFogEnvironment.class)
public class AtmosphericFogEnvironmentMixin {
	@Inject(method = "setupFog", at = @At("TAIL"))
	private void inferno$smokyFog(FogData fog, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, CallbackInfo ci, @Local(name = "partialTicks") float partialTicks) {
		float progress = (float) Math.pow(SmokyFogEvent.getProgress(partialTicks), 0.4);
		if (progress > 0) {
			fog.environmentalStart = Mth.lerp(progress, fog.environmentalStart, 0);
			fog.environmentalEnd = Mth.lerp(progress, fog.environmentalEnd, 16);
			fog.skyEnd = Mth.lerp(progress, fog.skyEnd, 16);
			fog.cloudEnd = Mth.lerp(progress, fog.cloudEnd, 16);
		}
	}

	@ModifyReturnValue(method = "getBaseColor", at = @At("RETURN"))
	private Vector3fc inferno$smokyFog(Vector3fc original, @Local(argsOnly = true) float partialTicks) {
		float progress = SmokyFogEvent.getProgress(partialTicks);
		if (progress > 0) {
			float green = original.y();
			float blue = original.z();
			green = Math.max(Math.min(0.2F, green), green - progress * 0.125F);
			blue = Math.max(Math.min(0.2F, blue), blue - progress * 0.25F);
			return new Vector3f(original.x(), green, blue);
		}
		return original;
	}
}
