package io.github.sths24.relicsreborn.keeper;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.DyeColor;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;


public class KeeperItem {

    public static ItemStack create() {
        ItemStack keeper = new ItemStack(Items.BANNER.pick(DyeColor.WHITE));
        keeper.set(
                DataComponents.CUSTOM_NAME,
                Component.literal("Relic Keeper"));
        keeper.set(DataComponents.MAX_STACK_SIZE, 1);
        return keeper;

    }

}
