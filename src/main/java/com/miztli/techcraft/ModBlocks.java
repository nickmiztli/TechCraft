package com.miztli.techcraft;

import com.miztli.techcraft.custom.block.SimpleFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TechCraft.MOD_ID);


    public static final RegistryObject<Block> PIG_IRION_BLOCK = BLOCKS.register("pig_iron_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(1.0F)
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
            ));
    public static final RegistryObject<Block> SIMPLE_FURNACE = BLOCKS.register("simple_furnace" ,
            () -> new SimpleFurnaceBlock(BlockBehaviour.Properties.of()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
