package moriyashiine.inferno.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import static moriyashiine.strawberrylib.api.module.SLibDataUtils.createBlockSoundCollection;
import static moriyashiine.strawberrylib.api.module.SLibRegistries.key;

public class InfernoBlockSoundSets {
	public static final ResourceKey<BlockSoundSet> SHINING_OAK_WOOD = key(Registries.BLOCK_SOUND_SET, "shining_oak_wood");
	public static final ResourceKey<BlockSoundSet> SHINING_OAK_WOOD_HANGING_SIGN = key(Registries.BLOCK_SOUND_SET, "shining_oak_wood_hanging_sign");
	public static final ResourceKey<BlockSoundSet> SHINING_OAK_LEAVES = key(Registries.BLOCK_SOUND_SET, "shining_oak_leaves");
	public static final ResourceKey<BlockSoundSet> SHINING_OAK_SAPLING = key(Registries.BLOCK_SOUND_SET, "shining_oak_sapling");
	public static final ResourceKey<BlockSoundSet> CHARRED_LOG = key(Registries.BLOCK_SOUND_SET, "charred_log");
	public static final ResourceKey<BlockSoundSet> SCORCHED_EARTH = key(Registries.BLOCK_SOUND_SET, "scorched_earth");

	public static void bootstrap(BootstrapContext<BlockSoundSet> context) {
		context.register(SHINING_OAK_WOOD, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.SHINING_OAK_WOOD_BREAK,
				InfernoSoundEvents.SHINING_OAK_WOOD_STEP,
				InfernoSoundEvents.SHINING_OAK_WOOD_PLACE,
				InfernoSoundEvents.SHINING_OAK_WOOD_HIT,
				InfernoSoundEvents.SHINING_OAK_WOOD_FALL)
		));
		context.register(SHINING_OAK_WOOD_HANGING_SIGN, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.SHINING_OAK_WOOD_HANGING_SIGN_BREAK,
				InfernoSoundEvents.SHINING_OAK_WOOD_HANGING_SIGN_STEP,
				InfernoSoundEvents.SHINING_OAK_WOOD_HANGING_SIGN_PLACE,
				InfernoSoundEvents.SHINING_OAK_WOOD_HANGING_SIGN_HIT,
				InfernoSoundEvents.SHINING_OAK_WOOD_HANGING_SIGN_FALL)
		));
		context.register(SHINING_OAK_LEAVES, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.SHINING_OAK_LEAVES_BREAK,
				InfernoSoundEvents.SHINING_OAK_LEAVES_STEP,
				InfernoSoundEvents.SHINING_OAK_LEAVES_PLACE,
				InfernoSoundEvents.SHINING_OAK_LEAVES_HIT,
				InfernoSoundEvents.SHINING_OAK_LEAVES_FALL)
		));
		context.register(SHINING_OAK_SAPLING, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.SHINING_OAK_SAPLING_BREAK,
				null,
				InfernoSoundEvents.SHINING_OAK_SAPLING_PLACE,
				null,
				null)
		));
		context.register(CHARRED_LOG, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.CHARRED_LOG_BREAK,
				InfernoSoundEvents.CHARRED_LOG_STEP,
				InfernoSoundEvents.CHARRED_LOG_PLACE,
				InfernoSoundEvents.CHARRED_LOG_HIT,
				InfernoSoundEvents.CHARRED_LOG_FALL)
		));
		context.register(SCORCHED_EARTH, new BlockSoundSet(1, 1, createBlockSoundCollection(
				InfernoSoundEvents.SCORCHED_EARTH_BREAK,
				InfernoSoundEvents.SCORCHED_EARTH_STEP,
				InfernoSoundEvents.SCORCHED_EARTH_PLACE,
				InfernoSoundEvents.SCORCHED_EARTH_HIT,
				InfernoSoundEvents.SCORCHED_EARTH_FALL)
		));
	}
}
