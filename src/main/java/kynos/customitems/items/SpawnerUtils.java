package kynos.customitems.items;

import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.List;
import java.util.Random;

public class SpawnerUtils {

    private static final List<EntityType> ENTITIES = List.of(
            EntityType.ZOMBIE,
            EntityType.SKELETON,
            EntityType.SPIDER
    );

    private static final Random RANDOM = new Random();
    private static final NamespacedKey SPAWNER_ENTITY_KEY = new NamespacedKey("kynos", "spawner_entity");

    public static ItemStack applyRandomEntity(ItemStack item) {
        EntityType entity = ENTITIES.get(RANDOM.nextInt(ENTITIES.size()));

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return item;

        meta.getPersistentDataContainer().set(
                SPAWNER_ENTITY_KEY,
                PersistentDataType.STRING,
                entity.name()
        );

        String entityName = switch (entity) {
            case ZOMBIE -> "Zombie";
            case SKELETON -> "Skeleton";
            case SPIDER -> "Spider";
            default -> entity.name();
        };

        meta.displayName(Component.text( entityName + " Spawner").color(NamedTextColor.RED).decoration(TextDecoration.ITALIC, false));
        item.setItemMeta(meta);
        return item;
    }

    public static EntityType getStoredEntity(ItemStack item) {
        if (item == null) return null;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return null;

        String entityName = meta.getPersistentDataContainer().get(SPAWNER_ENTITY_KEY, PersistentDataType.STRING);

        if (entityName == null) return null;
        return EntityType.valueOf(entityName);
    }
}