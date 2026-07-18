package com.allthemodium.tools;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.state.BlockState;

public class PaxelItem extends PickaxeItem {
    public PaxelItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        // Effective on Pickaxe, Axe, Shovel, and Hoe blocks
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE) || 
            state.is(BlockTags.MINEABLE_WITH_AXE) || 
            state.is(BlockTags.MINEABLE_WITH_SHOVEL) || 
            state.is(BlockTags.MINEABLE_WITH_HOE)) {
            return this.getTier().getSpeed();
        }
        return super.getDestroySpeed(stack, state);
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        // Correct for drops on Pickaxe, Axe, Shovel, and Hoe blocks
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE) || 
            state.is(BlockTags.MINEABLE_WITH_AXE) || 
            state.is(BlockTags.MINEABLE_WITH_SHOVEL) || 
            state.is(BlockTags.MINEABLE_WITH_HOE)) {
            return true;
        }
        return super.isCorrectToolForDrops(stack, state);
    }
}
