package kynos.customitems;

import kynos.customitems.items.ItemRegistry;
import kynos.customitems.recipes.RecipeRegistry;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Online.");

        ItemRegistry.registerAll();
        new RecipeRegistry(this).registerAll();

        getServer().getPluginManager().registerEvents(new CraftListener(), this);
        getServer().getPluginManager().registerEvents(new SpawnerPlaceListener(), this);

        getLogger().info("Loaded.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Offline.");
    }
}