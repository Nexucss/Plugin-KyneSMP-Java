package kynos.customitems;

import kynos.customitems.items.SpawnerUtils;
import org.bukkit.block.Block;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class SpawnerPlaceListener implements Listener {

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        Block block = event.getBlockPlaced();

        if (!(block.getState() instanceof CreatureSpawner spawner)) return;

        EntityType entity = SpawnerUtils.getStoredEntity(item);
        if (entity == null) return;

        // Applique l'entité au bloc
        spawner.setSpawnedType(entity);
        spawner.update();
    }
}