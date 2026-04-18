package com.miztli.techcraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TechCraft.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TECHCRAFT_MATERIALS =
            TABS.register("techcraft_materials", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.techcraft_materials"))
                    .icon(() -> new ItemStack(ModItems.PIG_IRON_INGOT.get()))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModBlocks.PIG_IRION_BLOCK.get());
                        pOutput.accept(ModBlocks.SIMPLE_FURNACE.get());


                        pOutput.accept(ModItems.PIG_IRON_INGOT.get());
                        pOutput.accept(ModItems.STEEL_INGOT.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}
