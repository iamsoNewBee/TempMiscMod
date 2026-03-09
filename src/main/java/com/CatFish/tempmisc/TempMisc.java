package com.CatFish.tempmisc;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = TempMisc.MODID, version = Tags.VERSION, name = "Temp Misc", acceptedMinecraftVersions = "[1.7.10]")
public class TempMisc {
    public static final String MODID = "tempmisc";

    @SidedProxy(clientSide = "com.CatFish.tempmisc.ClientProxy", serverSide = "com.CatFish.tempmisc.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
