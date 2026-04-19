package kynos.customitems.items;

import org.bukkit.Material;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ItemRegistry {

    private static final Map<String, CustomItem> items = new HashMap<>();

    public static void registerAll() {
        register(new CustomItem("knowledge", Material.KNOWLEDGE_BOOK, "Knowledge", true, ItemRarity.RARE, "player_soul"));
        register(new CustomItem("void", Material.KNOWLEDGE_BOOK, "Void", true, ItemRarity.EPIC, "cmd_sword"));
        register(new CustomItem("spawner", Material.SPAWNER, "Mysterious Spawner", true, ItemRarity.UNCOMMON, null));
    }

    private static void register(CustomItem item) {
        items.put(item.getId(), item);
    }

    public static CustomItem get(String id) {
        return items.get(id);
    }

    public static Collection<CustomItem> getAll() {
        return items.values();
    }

    public static CustomItem matchMaterial(ItemStack itemStack) {
        for (CustomItem item : items.values()) {
            if (item.getMaterial() == itemStack.getType()) return item;
        }
        return null;
    }

    public static CustomItem match(org.bukkit.inventory.ItemStack itemStack) {
        for (CustomItem item : items.values()) {
            if (item.matches(itemStack)) return item;
        }
        return null;
    }
}