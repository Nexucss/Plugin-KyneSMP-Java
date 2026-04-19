package kynos.customitems;

import kynos.customitems.items.ItemRegistry;
import kynos.customitems.items.SpawnerUtils;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class CraftListener implements Listener {

    private static final NamespacedKey ITEM_ID_KEY = new NamespacedKey("kynos", "item_id");

    @EventHandler
    public void onCraft(CraftItemEvent event) {
        ItemStack[] matrix = event.getInventory().getMatrix();

        for (ItemStack item : matrix) {
            if (item == null) continue;

            ItemMeta meta = item.getItemMeta();
            if (meta == null) continue;

            String itemId = meta.getPersistentDataContainer().get(ITEM_ID_KEY, PersistentDataType.STRING);

            if (itemId != null && ItemRegistry.get(itemId) == null) {
                event.setCancelled(true);
                return;
            }

            if (itemId == null && ItemRegistry.matchMaterial(item) != null) {
                event.setCancelled(true);
                return;
            }
        }

        ItemStack result = event.getInventory().getResult();
        if (result != null && result.getType() == Material.SPAWNER) {
            if (event.isShiftClick()) {
                event.setCancelled(true);
                return;
            }

            event.setCurrentItem(SpawnerUtils.applyRandomEntity(result.clone()));
        }
    }
}