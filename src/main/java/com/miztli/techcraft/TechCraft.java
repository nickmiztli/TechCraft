package com.miztli.techcraft;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TechCraft.MOD_ID)
public class TechCraft
{
    public static final String MOD_ID = "techcraft";

    public TechCraft(FMLJavaModLoadingContext context)    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);


        ModCreativeTabs.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
    }



    private void commonSetup(final FMLCommonSetupEvent event)    {
        System.out.println("Common Setup");
    }



    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)    {
        System.out.println("Servidor Iniciado");
    }



    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)        {
            System.out.println("Cliente Iniciado");
        }
    }
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class forgeEvents {
        @SubscribeEvent
        public static void onServerStarting(ServerStartingEvent event)    {
            System.out.println("Eventos Forge Bus");
        }
    }
}
