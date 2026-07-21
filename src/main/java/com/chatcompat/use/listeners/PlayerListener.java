package com.chatcompat.use.listeners;

import com.chatcompat.use.managers.ChatManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {

    private final ChatManager chatManager;

    public PlayerListener(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onAsyncChat(AsyncPlayerChatEvent event) {
        event.setCancelled(true);
        chatManager.sendLocalMessage(event.getPlayer(), event.getMessage());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (chatManager.hideJoinQuitMessages()) {
            event.setJoinMessage(null);
        } else {
            event.setJoinMessage("§8[§a+§8] §7" + event.getPlayer().getName());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerQuit(PlayerQuitEvent event) {
        if (chatManager.hideJoinQuitMessages()) {
            event.setQuitMessage(null);
        } else {
            event.setQuitMessage("§8[§c-§8] §7" + event.getPlayer().getName());
        }
    }

}
