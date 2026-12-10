package com.zocker160.betterbread.items;

import com.zocker160.betterbread.BetterBread;
import com.zocker160.betterbread.init.ModItems;
import com.zocker160.betterbread.util.IHasModel;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemBase extends Item implements IHasModel {

    public ItemBase(String name) {
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(CreativeTabs.MATERIALS);

        ModItems.ITEMS.add(this);
    }

    @Override
    public void registerModels() {
        BetterBread.proxy.registerItemRenderer(this, 0, "inventory");
    }
}