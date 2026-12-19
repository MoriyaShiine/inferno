package moriyashiine.inferno.datagen.provider;

import moriyashiine.inferno.common.Inferno;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class InfernoDynamicRegistryProvider extends FabricDynamicRegistryProvider {
	public InfernoDynamicRegistryProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		entries.addAll(registries.lookupOrThrow(Registries.BLOCK_SOUND_SET));
		entries.addAll(registries.lookupOrThrow(Registries.CONTEXT_INT_PROVIDER));
		entries.addAll(registries.lookupOrThrow(Registries.FEATURE));
		entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
	}

	@Override
	public String getName() {
		return Inferno.MOD_ID + "_dynamic";
	}
}
