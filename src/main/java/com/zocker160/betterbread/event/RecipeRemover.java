package com.zocker160.betterbread.event;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryModifiable;

@EventBusSubscriber
public class RecipeRemover {

    @SubscribeEvent
    public static void removeRecipes(RegistryEvent.Register<IRecipe> event) {
        IForgeRegistryModifiable registry = (IForgeRegistryModifiable) event.getRegistry();
        registry.remove(new ResourceLocation("minecraft:bread"));
        registry.remove(new ResourceLocation("minecraft:cookie"));
        registry.remove(new ResourceLocation("minecraft:cake"));
    }
}