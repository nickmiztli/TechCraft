package com.miztli.techcraft;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class JadePluginProvider implements IBlockComponentProvider {
    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        Player player = blockAccessor.getPlayer();
        ItemStack stack = player.getMainHandItem();

        if (stack.is(ModItems.PIG_IRON_INGOT.get())) {

            float percent = player.getCooldowns().getCooldownPercent(stack.getItem(), 0);

            if (percent > 0) {
                int display = (int)(percent * 100);
                iTooltip.add(Component.literal("Enfriando: " + display + "%"));
            } else {
                iTooltip.add(Component.literal("Listo"));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation("techcraft", "basic_provider");
    }
}
