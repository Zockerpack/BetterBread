package com.zocker160.betterbread.init;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModRecipes {

    public static void init() {
        GameRegistry.addSmelting(ModItems.DOUGH, new ItemStack(Items.BREAD), 0.35F);
    }
}