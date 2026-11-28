package net.erzekawek.veyl.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;

public class VeylDoublePlantBlock extends DoublePlantBlock {
    private final TagKey<Block> placeableOn;

    public VeylDoublePlantBlock(TagKey<Block> placeableOn, Properties properties) {
        super(properties);
        this.placeableOn = placeableOn;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            return level.getBlockState(pos.below()).is(placeableOn);
        }
        return super.canSurvive(state, level, pos);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        ItemInstance tool = builder.getParameter(LootContextParams.TOOL);
        if (tool != null && (tool.is(Items.SHEARS)
                || (tool instanceof ItemStack stack
                && EnchantmentHelper.getEnchantmentsForCrafting(stack).keySet().stream()
                .anyMatch(e -> e.is(Enchantments.SILK_TOUCH))))) {
            return List.of(new ItemStack(this));
        }
        return List.of();
    }

}
