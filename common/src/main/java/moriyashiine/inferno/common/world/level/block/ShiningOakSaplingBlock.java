package moriyashiine.inferno.common.world.level.block;

import moriyashiine.inferno.common.tag.InfernoBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;

public class ShiningOakSaplingBlock extends SaplingBlock {
	private final TreeGrower alternateTreeGrower;

	public ShiningOakSaplingBlock(TreeGrower treeGrower, TreeGrower alternateTreeGrower, Properties settings) {
		super(treeGrower, settings);
		this.alternateTreeGrower = alternateTreeGrower;
	}

	@Override
	public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
		if (state.getValue(STAGE) == 0) {
			level.setBlock(pos, state.cycle(STAGE), Block.UPDATE_NONE);
		} else {
			TreeGrower grower;
			BlockState baseState = level.getBlockState(pos.below(2));
			if (baseState.is(InfernoBlockTags.GENERIC_IRON_BLOCKS)) {
				grower = treeGrower;
			} else if (baseState.is(InfernoBlockTags.GENERIC_GOLD_BLOCKS)) {
				grower = alternateTreeGrower;
			} else {
				grower = random.nextBoolean() ? treeGrower : alternateTreeGrower;
			}
			grower.growTree(level, level.getChunkSource().getGenerator(), pos, state, random);
		}
	}
}
