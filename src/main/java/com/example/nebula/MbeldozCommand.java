package com.example.nebula;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class MbeldozCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "mbeldoz";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/mbeldoz <test|reload>";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {

        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText("§eUsage: /mbeldoz test"));
            sender.addChatMessage(new ChatComponentText("§eUsage: /mbeldoz reload"));
            return;
        }

        if ("test".equalsIgnoreCase(args[0])) {
            String url = (MbeldozConfig.webhookUrl == null) ? "" : MbeldozConfig.webhookUrl.trim();
            if (url.length() == 0) {
                sender.addChatMessage(new ChatComponentText("§cWebhook URL is empty. Set it in config/nebulawebhook.cfg"));
                return;
            }

            DiscordWebhookSender.sendAsync(url, "@everyone NEBULA-WEBHOOK");
            sender.addChatMessage(new ChatComponentText("§aSent test webhook."));
            return;
        }

        if ("reload".equalsIgnoreCase(args[0])) {
            MbeldozConfig.load();
            sender.addChatMessage(new ChatComponentText("§aReloaded config."));
            sender.addChatMessage(new ChatComponentText("§7Webhook URL set: " + (!MbeldozConfig.webhookUrl.trim().isEmpty())));
            sender.addChatMessage(new ChatComponentText("§7Blacklist: " + MbeldozConfig.blacklist));
            return;
        }

        sender.addChatMessage(new ChatComponentText("§cUnknown option: " + args[0]));
        sender.addChatMessage(new ChatComponentText("§eUsage: /mbeldoz <test|reload>"));
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
