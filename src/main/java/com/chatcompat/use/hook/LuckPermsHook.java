package com.chatcompat.use.hook;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.cacheddata.CachedMetaData;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.Optional;

public class LuckPermsHook {

    private static LuckPerms api;
    private static boolean loaded = false;

    public static boolean setup() {
        if (Bukkit.getPluginManager().getPlugin("LuckPerms") == null) {
            Bukkit.getLogger().info("[ChatCompat] LuckPerms not found — using player names only.");
            return false;
        }
        try {
            RegisteredServiceProvider<LuckPerms> provider = Bukkit.getServicesManager().getRegistration(LuckPerms.class);
            if (provider != null) {
                api = provider.getProvider();
            } else {
                api = LuckPermsProvider.get();
            }
            loaded = true;
            Bukkit.getLogger().info("[ChatCompat] LuckPerms hooked successfully.");
            return true;
        } catch (Exception e) {
            Bukkit.getLogger().warning("[ChatCompat] Failed to hook LuckPerms: " + e.getMessage());
            return false;
        }
    }

    public static Optional<String> getPrefix(Player player) {
        if (!loaded || api == null) return Optional.empty();
        try {
            User user = api.getUserManager().getUser(player.getUniqueId());
            if (user == null) return Optional.empty();
            CachedMetaData meta = user.getCachedData().getMetaData();
            String prefix = meta.getPrefix();
            return prefix != null ? Optional.of(prefix) : Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public static Optional<String> getSuffix(Player player) {
        if (!loaded || api == null) return Optional.empty();
        try {
            User user = api.getUserManager().getUser(player.getUniqueId());
            if (user == null) return Optional.empty();
            CachedMetaData meta = user.getCachedData().getMetaData();
            String suffix = meta.getSuffix();
            return suffix != null ? Optional.of(suffix) : Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public static Optional<String> getPrimaryGroup(Player player) {
        if (!loaded || api == null) return Optional.empty();
        try {
            User user = api.getUserManager().getUser(player.getUniqueId());
            if (user == null) return Optional.empty();
            String group = user.getPrimaryGroup();
            return group != null ? Optional.of(group) : Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public static boolean isLoaded() {
        return loaded;
    }
}
