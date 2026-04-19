package kynos.customitems.recipes;

import kynos.customitems.items.ItemRegistry;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public class RecipeRegistry {

    private final JavaPlugin plugin;

    public RecipeRegistry(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void registerAll() {
        registerKnowledgeCraft();
        registerVoidCraft();
        registerSpawnerCraft();
    }

    private void registerKnowledgeCraft() {
        NamespacedKey key = new NamespacedKey(plugin, "knowledge_craft");
        ShapelessRecipe recipe = new ShapelessRecipe(key, ItemRegistry.get("knowledge").build());
        recipe.addIngredient(Material.NETHER_STAR);
        recipe.addIngredient(Material.ECHO_SHARD);
        recipe.addIngredient(Material.BOOK);
        recipe.addIngredient(Material.BLAZE_POWDER);
        plugin.getServer().addRecipe(recipe);
    }

    private void registerVoidCraft() {
        NamespacedKey key = new NamespacedKey(plugin, "void_craft");
        ShapedRecipe recipe = new ShapedRecipe(key, ItemRegistry.get("void").build());

        recipe.shape(
                " # ",
                "#K#",
                " # "
        );

        recipe.setIngredient('#', Material.BARRIER);
        recipe.setIngredient('K', new RecipeChoice.ExactChoice(
                ItemRegistry.get("knowledge").build()
        ));

        plugin.getServer().addRecipe(recipe);
    }

    private void registerSpawnerCraft() {
        NamespacedKey key = new NamespacedKey(plugin, "spawner_craft");
        ShapedRecipe recipe = new ShapedRecipe(key, ItemRegistry.get("spawner").build());

        recipe.shape(
                "#"
        );

        recipe.setIngredient('#', Material.BARRIER);

        plugin.getServer().addRecipe(recipe);
    }
}