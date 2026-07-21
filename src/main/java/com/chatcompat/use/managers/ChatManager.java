package com.chatcompat.use.managers;

import com.chatcompat.use.ChatCompat;
import com.chatcompat.use.hook.LuckPermsHook;
import com.chatcompat.use.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ChatManager {

    private static ChatManager instance;
    private final ChatCompat plugin;
    private final Map<UUID, BookData> pendingTellBooks = new HashMap<>();

    public static class BookData {
        public final String sender;
        public final String message;
        public BookData(String sender, String message) {
            this.sender = sender;
            this.message = message;
        }
    }

    private ChatManager(ChatCompat plugin) {
        this.plugin = plugin;
    }

    public static ChatManager getInstance(ChatCompat plugin) {
        if (instance == null) {
            instance = new ChatManager(plugin);
        }
        return instance;
    }

    public static ChatManager getInstance() {
        return instance;
    }

    public int getLocalRadius() {
        return plugin.getConfig().getInt("local-chat-radius", 15);
    }

    public String getLocalFormat() {
        return plugin.getConfig().getString("local-format", "&7[L] &f{player}&7: &f{message}");
    }

    public String getGlobalFormat() {
        return plugin.getConfig().getString("global-format", "&6[G] &6{player}&6: &f{message}");
    }

    public String getTellFormat() {
        return plugin.getConfig().getString("tell-format", "&d[Tell] &d{player} &7-> &d{target}&7: &f{message}");
    }

    public Material getGlobalCostMaterial() {
        String mat = plugin.getConfig().getString("global-cost-material", "PAPER");
        try {
            return Material.valueOf(mat.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Material.PAPER;
        }
    }

    public int getGlobalCostAmount() {
        return plugin.getConfig().getInt("global-cost-amount", 1);
    }

    public Material getTellCostMaterial() {
        String mat = plugin.getConfig().getString("tell-cost-material", "PAPER");
        try {
            return Material.valueOf(mat.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Material.PAPER;
        }
    }

    public int getTellCostAmount() {
        return plugin.getConfig().getInt("tell-cost-amount", 1);
    }

    public String getParrotEntity() {
        return plugin.getConfig().getString("parrot-entity", "PARROT");
    }

    public boolean isParrotDropWrittenBook() {
        return plugin.getConfig().getBoolean("parrot-drop-written-book", true);
    }

    public boolean hideOtherAdvancements() {
        return plugin.getConfig().getBoolean("hide-other-advancements", true);
    }

    public boolean hideJoinQuitMessages() {
        return plugin.getConfig().getBoolean("hide-join-quit-messages", true);
    }

    private String applyPlayerPlaceholders(String format, Player player) {
        String result = format.replace("{player}", player.getName());

        String prefix = LuckPermsHook.isLoaded()
                ? LuckPermsHook.getPrefix(player).orElse("")
                : "";
        String suffix = LuckPermsHook.isLoaded()
                ? LuckPermsHook.getSuffix(player).orElse("")
                : "";
        String group = LuckPermsHook.isLoaded()
                ? LuckPermsHook.getPrimaryGroup(player).orElse("")
                : "";

        return result.replace("{prefix}", prefix)
                .replace("{suffix}", suffix)
                .replace("{group}", group);
    }

    public void sendLocalMessage(Player sender, String message) {
        String formatted = applyPlayerPlaceholders(getLocalFormat(), sender)
                .replace("{message}", message);
        int radius = getLocalRadius();
        Location senderLoc = sender.getLocation();
        World world = sender.getWorld();

        sender.sendMessage(Utils.colorize(formatted));

        for (Player recipient : Bukkit.getOnlinePlayers()) {
            if (recipient.equals(sender)) continue;
            if (recipient.getWorld().equals(world) && recipient.getLocation().distance(senderLoc) <= radius) {
                recipient.sendMessage(Utils.colorize(formatted));
            }
        }
    }

    public void sendGlobalMessage(Player sender, String message) {
        String formatted = applyPlayerPlaceholders(getGlobalFormat(), sender)
                .replace("{message}", message);

        for (Player recipient : Bukkit.getOnlinePlayers()) {
            recipient.sendMessage(Utils.colorize(formatted));
        }
    }

    public void sendTellMessage(Player sender, Player target, String message) {
        String formattedSender = applyPlayerPlaceholders(getTellFormat(), sender)
                .replace("{target}", target.getName())
                .replace("{message}", message);
        String formattedTarget = applyPlayerPlaceholders(getTellFormat(), sender)
                .replace("{target}", target.getName())
                .replace("{message}", message);

        sender.sendMessage(Utils.colorize(formattedSender));
        target.sendMessage(Utils.colorize(formattedTarget));

        BookData data = new BookData(sender.getName(), message);
        pendingTellBooks.put(target.getUniqueId(), data);
    }

    public BookData getPendingBook(UUID playerUuid) {
        return pendingTellBooks.remove(playerUuid);
    }

    public boolean consumeItem(Player player, Material material, int amount) {
        ItemStack[] contents = player.getInventory().getContents();
        int total = 0;
        for (ItemStack item : contents) {
            if (item != null && item.getType() == material) {
                total += item.getAmount();
            }
        }
        if (total < amount) {
            return false;
        }
        int toRemove = amount;
        for (int i = 0; i < contents.length && toRemove > 0; i++) {
            ItemStack item = contents[i];
            if (item != null && item.getType() == material) {
                int remove = Math.min(item.getAmount(), toRemove);
                item.setAmount(item.getAmount() - remove);
                toRemove -= remove;
                if (item.getAmount() <= 0) {
                    contents[i] = null;
                }
            }
        }
        player.getInventory().setContents(contents);
        player.updateInventory();
        return true;
    }

    public ItemStack createTellBook(String senderName, String message) {
        ItemStack book = new ItemStack(Material.WRITTEN_BOOK);
        BookMeta meta = (BookMeta) book.getItemMeta();
        if (meta != null) {
            meta.setTitle("§dMensagem de " + senderName);
            meta.setAuthor(senderName);
            meta.addPage("§6Mensagem de " + senderName + "\n\n§7" + message);
            book.setItemMeta(meta);
        }
        return book;
    }
}
