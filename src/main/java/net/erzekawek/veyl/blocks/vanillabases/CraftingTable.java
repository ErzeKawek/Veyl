package net.erzekawek.veyl.blocks.vanillabases;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CraftingTable extends CraftingTableBlock {
    public CraftingTable(Properties properties) {
        super(properties);
    }

    @Override
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        Block self = state.getBlock();
        ContainerLevelAccess access = ContainerLevelAccess.create(level, pos);
        return new SimpleMenuProvider(
                (containerId, inventory, player) -> new CraftingMenu(containerId, inventory, access) {
                    @Override
                    public boolean stillValid(Player player) {
                        return AbstractContainerMenu.stillValid(access, player, self);
                    }
                },
                Component.translatable("container.crafting"));
    }
}
