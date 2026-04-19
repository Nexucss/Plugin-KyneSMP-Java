package kynos.customitems.items;

import org.bukkit.Material;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

public class CustomItem {

    private final String id;
    private final Material material;
    private final String displayName;
    private final boolean glint;
    private final String itemModel;
    private final ItemRarity rarity;

    public CustomItem(String id, Material material, String displayName, boolean glint, ItemRarity rarity, String itemModel) {
        this.id = id;
        this.material = material;
        this.displayName = displayName;
        this.glint = glint;
        this.itemModel = itemModel;
        this.rarity = rarity;
    }

    public ItemStack build() {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        meta.displayName(Component.text(displayName).decoration(TextDecoration.ITALIC, false));
        meta.setEnchantmentGlintOverride(glint);
        meta.setRarity(rarity);

        if (!(itemModel == null)) meta.setItemModel(new NamespacedKey("test", itemModel));

        meta.getPersistentDataContainer().set(
                new NamespacedKey("kynos", "item_id"),
                PersistentDataType.STRING,
                id
        );

        item.setItemMeta(meta);
        return item;
    }

    public boolean matches(ItemStack item) {
        if (item == null) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;

        String itemId = meta.getPersistentDataContainer().get(
                new NamespacedKey("kynos", "item_id"),
                PersistentDataType.STRING
        );

        return id.equals(itemId);
    }

    public String getId() { return id; }
    public Material getMaterial() { return material; }
    public String getDisplayName() { return displayName; }
}