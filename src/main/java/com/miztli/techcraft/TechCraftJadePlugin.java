package com.miztli.techcraft;

import com.miztli.techcraft.custom.block.SimpleFurnaceBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class TechCraftJadePlugin implements IWailaPlugin {
    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(
                new JadePluginProvider(),
                SimpleFurnaceBlock.class
        );
    }
}
