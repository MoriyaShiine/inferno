package moriyashiine.inferno.datagen.provider;

import moriyashiine.inferno.common.init.InfernoBlockSoundSets;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockSoundSetTags;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.concurrent.CompletableFuture;

public class InfernoBlockSoundSetTagsProvider extends FabricTagsProvider<BlockSoundSet> {
	public InfernoBlockSoundSetTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, Registries.BLOCK_SOUND_SET, registriesFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		builder(BlockSoundSetTags.SOUNDS_WOODEN)
				.add(InfernoBlockSoundSets.SHINING_OAK_WOOD);
	}
}
