package moriyashiine.inferno.datagen;

import moriyashiine.inferno.common.init.InfernoBlockSoundSets;
import moriyashiine.inferno.common.init.InfernoContextIntProviders;
import moriyashiine.inferno.common.init.InfernoWorldGeneration;
import moriyashiine.inferno.datagen.provider.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class InfernoDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(InfernoBlockLootSubProvider::new);
		pack.addProvider(InfernoBlockSoundSetTagsProvider::new);
		InfernoBlockTagsProvider blockTagsProvider = pack.addProvider(InfernoBlockTagsProvider::new);
		pack.addProvider(InfernoDynamicRegistryProvider::new);
		pack.addProvider(InfernoEntityTypeTagsProvider::new);
		pack.addProvider((output, registriesFuture) -> new InfernoItemTagsProvider(output, registriesFuture, blockTagsProvider));
		pack.addProvider(InfernoModelProvider::new);
		pack.addProvider(InfernoRecipeProvider::new);
		pack.addProvider(InfernoSoundsProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.BLOCK_SOUND_SET, InfernoBlockSoundSets::bootstrap);
		registryBuilder.add(Registries.FEATURE, InfernoWorldGeneration::bootstrapFeature);
		registryBuilder.add(Registries.PLACED_FEATURE, InfernoWorldGeneration::bootstrapPlacedFeature);
	}

	@Override
	public void buildReloadableRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.CONTEXT_INT_PROVIDER, InfernoContextIntProviders::bootstrap);
	}
}
