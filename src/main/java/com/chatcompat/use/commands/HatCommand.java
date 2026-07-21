package com.chatcompat.use.commands;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class HatCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando.");
            return true;
        }

        Player player = (Player) sender;
        PlayerInventory inv = player.getInventory();

        ItemStack hand = inv.getItemInMainHand();
        if (hand == null || hand.getType() == Material.AIR) {
            player.sendMessage("§cSegure um item na mão para usar como chapéu!");
            return true;
        }

        ItemStack currentHelmet = inv.getHelmet();

        inv.setHelmet(hand.clone());
        hand.setAmount(0);

        if (currentHelmet != null && currentHelmet.getType() != Material.AIR) {
            inv.setItemInMainHand(currentHelmet);
        }

        player.sendMessage("§aChapéu equipado!");
        return true;
    }
}
