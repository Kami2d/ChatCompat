package com.chatcompat.use;

import com.chatcompat.use.commands.GlobalCommand;
import com.chatcompat.use.commands.HatCommand;
import com.chatcompat.use.commands.TellCommand;
import com.chatcompat.use.hook.LuckPermsHook;
import com.chatcompat.use.listeners.PlayerListener;
import com.chatcompat.use.listeners.ParrotListener;
import com.chatcompat.use.managers.ChatManager;
import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatCompat extends JavaPlugin {

    private ChatManager chatManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadConfig();

        chatManager = ChatManager.getInstance(this);

        getCommand("g").setExecutor(new GlobalCommand(chatManager));
        getCommand("tell").setExecutor(new TellCommand(chatManager));
        getCommand("hat").setExecutor(new HatCommand());

        getServer().getPluginManager().registerEvents(new PlayerListener(chatManager), this);
        getServer().getPluginManager().registerEvents(new ParrotListener(chatManager), this);

        LuckPermsHook.setup();

        if (chatManager.hideOtherAdvancements()) {
            for (World world : Bukkit.getWorlds()) {
                world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
            }
        }

        getServer().getConsoleSender().sendMessage("");
        getServer().getConsoleSender().sendMessage("§6============================================================");
        getServer().getConsoleSender().sendMessage("§6        §e* §6* §e*§6   ChatCompat System   §e* §6* §e*");
        getServer().getConsoleSender().sendMessage("§6");
        getServer().getConsoleSender().sendMessage("§6        §a§l>>> §2Plugin iniciado com sucesso §a§l<<<");
        getServer().getConsoleSender().sendMessage("§6");
        getServer().getConsoleSender().sendMessage("§6        §dPowered by §5Kamee2D");
        getServer().getConsoleSender().sendMessage("§6        §9Discord: §bcode.tg");
        getServer().getConsoleSender().sendMessage("§6============================================================");
        getServer().getConsoleSender().sendMessage("");
        getLogger().info(getDescription().getName() + " has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info(getDescription().getName() + " has been disabled!");
    }

    public ChatManager getChatManager() {
        return chatManager;
    }
}
