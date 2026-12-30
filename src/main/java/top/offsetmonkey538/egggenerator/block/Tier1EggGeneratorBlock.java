package top.offsetmonkey538.egggenerator.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import top.offsetmonkey538.egggenerator.ModBlocks;
import top.offsetmonkey538.egggenerator.block.entity.Tier1EggGeneratorBlockEntity;

public class Tier1EggGeneratorBlock extends AbstractEggGeneratorBlock {

    public Tier1EggGeneratorBlock() {
        super(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK));
    }

    @Override
    protected com.mojang.serialization.MapCodec<Tier1EggGeneratorBlock> getCodec() { return com.mojang.serialization.MapCodec.unit(this); }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return world.isClient ? null : checkType(type, ModBlocks.TIER_1_EGG_GENERATOR_ENTITY);
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new Tier1EggGeneratorBlockEntity(pos, state);
    }
}
