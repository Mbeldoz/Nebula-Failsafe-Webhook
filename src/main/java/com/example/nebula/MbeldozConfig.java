package com.example.nebula;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class MbeldozConfig {

    public static String webhookUrl = "";
    public static String blacklist = ""; // "Tp (low)|Player Looking|Player Close"

    private static Configuration config;

    public static void load() {
        try {
            File cfgFile = new File("config", NebulaWebhookMod.MODID + ".cfg");
            config = new Configuration(cfgFile);

            config.load();
            webhookUrl = config.getString("webhookUrl", "general", "", "Discord webhook URL");
            blacklist = config.getString("blacklist", "general", "", "Blacklist words separated by |");

            if (config.hasChanged()) config.save();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    public static void save() {
        try {
            if (config != null && config.hasChanged()) config.save();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}
