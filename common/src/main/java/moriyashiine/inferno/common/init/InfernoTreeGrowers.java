package moriyashiine.inferno.common.init;

import moriyashiine.inferno.common.Inferno;
import net.minecraft.core.Holder;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;

public class InfernoTreeGrowers {
	public static final TreeGrower IRON_SHINING_OAK = new TreeGrower(
			Inferno.id("iron_shining_oak").toString(),
			WeightedList.of(InfernoWorldGeneration.IRON_SHINING_OAK_TREE),
			WeightedList.of(),
			WeightedList.of(),
			InfernoWorldGeneration.IRON_SHINING_OAK_TREE
	);
	public static final TreeGrower GOLDEN_SHINING_OAK = new TreeGrower(
			Inferno.id("golden_shining_oak").toString(),
			WeightedList.of(InfernoWorldGeneration.GOLDEN_SHINING_OAK_TREE),
			WeightedList.of(),
			WeightedList.of(),
			InfernoWorldGeneration.GOLDEN_SHINING_OAK_TREE
	);

	public static TreeFeature.Builder shiningOak(Holder<BlockStateProvider> belowTrunkProvider, Block leaves) {
		return new TreeFeature.Builder(
				BlockStateProvider.of(InfernoBlocks.SHINING_OAK_LOG),
				new CherryTrunkPlacer(
						7,
						1,
						0,
						UniformInt.of(2, 3),
						UniformInt.of(2, 4),
						UniformInt.of(-4, -3),
						UniformInt.of(-1, 0)
				),
				BlockStateProvider.of(leaves),
				new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F),
				new TwoLayersFeatureSize(1, 0, 2),
				belowTrunkProvider
		).ignoreVines();
	}
}
