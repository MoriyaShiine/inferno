package moriyashiine.inferno.common.init;

import moriyashiine.inferno.common.Inferno;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class InfernoWorldGeneration {
	public static final ResourceKey<Feature> IRON_SHINING_OAK_TREE = ResourceKey.create(Registries.FEATURE, Inferno.id("iron_shining_oak_tree"));
	public static final ResourceKey<PlacedFeature> IRON_SHINING_OAK_TREE_CHECKED = ResourceKey.create(Registries.PLACED_FEATURE, Inferno.id("iron_shining_oak_tree_checked"));

	public static final ResourceKey<Feature> GOLDEN_SHINING_OAK_TREE = ResourceKey.create(Registries.FEATURE, Inferno.id("golden_shining_oak_tree"));
	public static final ResourceKey<PlacedFeature> GOLDEN_SHINING_OAK_TREE_CHECKED = ResourceKey.create(Registries.PLACED_FEATURE, Inferno.id("golden_shining_oak_tree_checked"));

	public static void bootstrapFeature(BootstrapContext<Feature> context) {
		HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
		Holder<BlockStateProvider> belowTrunkProvider = blockStateProviders.getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE);

		context.register(IRON_SHINING_OAK_TREE, InfernoTreeGrowers.shiningOak(belowTrunkProvider, InfernoBlocks.IRON_SHINING_OAK_LEAVES).build());
		context.register(GOLDEN_SHINING_OAK_TREE, InfernoTreeGrowers.shiningOak(belowTrunkProvider, InfernoBlocks.GOLDEN_SHINING_OAK_LEAVES).build());
	}

	public static void bootstrapPlacedFeature(BootstrapContext<PlacedFeature> context) {
		HolderGetter<Feature> features = context.lookup(Registries.FEATURE);
		PlacementUtils.register(context, IRON_SHINING_OAK_TREE_CHECKED, features.getOrThrow(IRON_SHINING_OAK_TREE), PlacementUtils.filteredByBlockSurvival(InfernoBlocks.SHINING_OAK_SAPLING));
		PlacementUtils.register(context, GOLDEN_SHINING_OAK_TREE_CHECKED, features.getOrThrow(GOLDEN_SHINING_OAK_TREE), PlacementUtils.filteredByBlockSurvival(InfernoBlocks.SHINING_OAK_SAPLING));
	}
}
