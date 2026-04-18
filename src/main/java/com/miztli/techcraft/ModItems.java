package com.miztli.techcraft;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.swing.plaf.PanelUI;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TechCraft.MOD_ID);

    public static final RegistryObject<Item> PIG_IRON_INGOT =
            ITEMS.register("pig_iron_ingot" ,
                    () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_INGOT = ITEMS.register("steel_ingot" ,
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PIG_IRON_BLOCK = ITEMS.register("pig_iron_block",
            ()-> new BlockItem(ModBlocks.PIG_IRION_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> SIMPLE_FURNACE = ITEMS.register("simple_furnace",
            ()-> new BlockItem(ModBlocks.SIMPLE_FURNACE.get(), new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
