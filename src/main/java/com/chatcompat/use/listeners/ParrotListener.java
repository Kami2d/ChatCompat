package com.chatcompat.use.listeners;

import com.chatcompat.use.managers.ChatManager;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;

public class ParrotListener implements Listener {

    private final ChatManager chatManager;

    public ParrotListener(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @EventHandler
    public void onParrotDeath(EntityDeathEvent event) {
        if (!(event.getEntity() instanceof Parrot)) return;

        Parrot parrot = (Parrot) event.getEntity();
        if (parrot.getCustomName() == null || !parrot.getCustomName().startsWith("§dMensagem de ")) return;

        event.getDrops().clear();

        Player killer = parrot.getKiller();
        if (killer == null) return;

        String senderName = parrot.getCustomName().replace("§dMensagem de ", "");

        ChatManager.BookData data = chatManager.getPendingBook(killer.getUniqueId());
        if (data != null && data.sender.equals(senderName)) {
            killer.getInventory().addItem(chatManager.createTellBook(data.sender, data.message));
        }
    }

    @EventHandler
    public void onParrotDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Parrot)) return;
        Parrot parrot = (Parrot) event.getEntity();
        if (parrot.getCustomName() != null && parrot.getCustomName().startsWith("§dMensagem de ")) {
            if (!(event.getDamager() instanceof Player)) {
                event.setCancelled(true);
            }
        }
    }
}
