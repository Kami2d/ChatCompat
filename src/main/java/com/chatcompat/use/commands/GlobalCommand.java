package com.chatcompat.use.commands;

import com.chatcompat.use.managers.ChatManager;
import com.chatcompat.use.utils.Utils;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GlobalCommand implements CommandExecutor {

    private final ChatManager chatManager;

    public GlobalCommand(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§cUso: /g <mensagem>");
            return true;
        }

        Player player = (Player) sender;
        String message = String.join(" ", args);

        Material costMaterial = chatManager.getGlobalCostMaterial();
        int costAmount = chatManager.getGlobalCostAmount();

        if (!chatManager.consumeItem(player, costMaterial, costAmount)) {
            player.sendMessage("§cVocê precisa de " + costAmount + " " + costMaterial.name() + " para usar o chat global!");
            return true;
        }

        chatManager.sendGlobalMessage(player, message);
        return true;
    }
}
