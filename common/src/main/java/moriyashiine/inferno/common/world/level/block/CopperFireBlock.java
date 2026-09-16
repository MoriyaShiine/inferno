package moriyashiine.inferno.common.world.level.block;

import moriyashiine.inferno.common.tag.InfernoBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CopperFireBlock extends FireBlock {
	public CopperFireBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return canSurviveOnBlock(level.getBlockState(pos.below()));
	}

	public static boolean canSurviveOnBlock(BlockState state) {
		return state.is(InfernoBlockTags.COPPER_FIRE_BASE_BLOCKS);
	}
}
