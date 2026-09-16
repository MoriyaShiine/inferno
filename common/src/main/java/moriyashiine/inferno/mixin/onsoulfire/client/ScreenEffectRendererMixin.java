package moriyashiine.inferno.mixin.onsoulfire.client;

import com.llamalad7.mixinextras.sugar.Local;
import moriyashiine.inferno.client.renderer.entity.state.SoulFireRenderState;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.resources.model.sprite.SpriteId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Environment(EnvType.CLIENT)
@Mixin(ScreenEffectRenderer.class)
public class ScreenEffectRendererMixin {
	@Unique
	private static final SpriteId SOUL_FIRE_1 = Sheets.BLOCKS_MAPPER.defaultNamespaceApply("soul_fire_1");

	@ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/model/sprite/SpriteGetter;get(Lnet/minecraft/client/resources/model/sprite/SpriteId;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;"))
	private SpriteId inferno$onSoulFire(SpriteId id, @Local(name = "avatarRenderState") AvatarRenderState avatarRenderState) {
		SoulFireRenderState soulFireRenderState = avatarRenderState.getData(SoulFireRenderState.KEY);
		if (soulFireRenderState != null && soulFireRenderState.renderSoulFire) {
			return SOUL_FIRE_1;
		}
		return id;
	}
}
