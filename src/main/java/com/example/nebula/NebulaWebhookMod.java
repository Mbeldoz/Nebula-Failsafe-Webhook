package com.example.nebula;

import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
        modid = NebulaWebhookMod.MODID,
        name = NebulaWebhookMod.NAME,
        version = NebulaWebhookMod.VERSION,
        clientSideOnly = true
)
public class NebulaWebhookMod {

    public static final String MODID = "nebulawebhook";
    public static final String NAME = "Nebula Webhook";
    public static final String VERSION = "1.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MbeldozConfig.load();
        ClientCommandHandler.instance.registerCommand(new MbeldozCommand());
        LogFileTailer.start();
        System.out.println("[NebulaWebhook] Loaded.");
    }
}
