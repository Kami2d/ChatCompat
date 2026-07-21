package com.chatcompat.use.commands;

import com.chatcompat.use.managers.ChatManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.EntityType;

public class TellCommand implements CommandExecutor {

    private final ChatManager chatManager;

    public TellCommand(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("\u00a7cOnly players can use this command.");
            return true;
        }
        if (args.length < 2) {
            sender.sendMessage("\u00a7cUsage: /tell <player> <message>");
            return true;
        }
        Player player = (Player) sender;
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage("\u00a7cPlayer not found.");
            return true;
        }
        if (target.equals(player)) {
            player.sendMessage("\u00a7cYou cannot tell yourself.");
            return true;
        }
        Material cost = chatManager.getTellCostMaterial();
        int amount = chatManager.getTellCostAmount();
        if (!chatManager.consumeItem(player, cost, amount)) {
            player.sendMessage("\u00a7cYou need " + amount + " " + cost.name() + " for /tell!");
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < args.length; i++) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(args[i]);
        }
        String message = sb.toString();
        chatManager.sendTellMessage(player, target, message);
        spawnTellParrot(target);
        return true;
    }

    private void spawnTellParrot(Player target) {
        Location loc = target.getLocation();
        try {
            String parrStr = chatManager.getParrotEntity();
            EntityType et = EntityType.valueOf(parrStr);
            Parrot parrot = (Parrot) target.getWorld().spawnEntity(loc, et);
            parrot.setCustomName("\u00a7dMensagem de " + target.getName());
            parrot.setCustomNameVisible(true);
            if (parrot instanceof Tameable) {
                Tameable tame = (Tameable) parrot;
                tame.setTamed(true);
                tame.setOwner(target);
            }
        } catch (Exception e) {
            target.sendMessage("\u00a7cError spawning parrot.");
        }
    }
}