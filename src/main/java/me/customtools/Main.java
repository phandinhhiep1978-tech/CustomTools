package me.customtools;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private RecipeManager recipes;

    @Override
    public void onEnable() {
        ToolItems.init(this);
        recipes = new RecipeManager(this);
        recipes.register();

        getServer().getPluginManager().registerEvents(new ToolListener(recipes), this);

        PluginCommand cmd = getCommand("customtools");
        if (cmd != null) {
            CommandHandler handler = new CommandHandler();
            cmd.setExecutor(handler);
            cmd.setTabCompleter(handler);
        }
    }

    @Override
    public void onDisable() {
        if (recipes != null) recipes.unregister();
    }
}
