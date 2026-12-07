package me.customtools;

import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapedRecipe;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** Registers the 5 shaped recipes. The center tool matches by material only; meta is handled in ToolListener. */
public class RecipeManager {
    private final Main plugin;
    private final Map<NamespacedKey, ToolType> recipes = new LinkedHashMap<>();

    public RecipeManager(Main plugin) {
        this.plugin = plugin;
    }

    public void register() {
        add(ToolType.SWORD, new String[]{"III", "IXI", "III"});
        add(ToolType.AXE, new String[]{"SSS", "SXS", "GIG"});
        add(ToolType.PICKAXE, new String[]{"SSS", "IXI", "ITI"});
        add(ToolType.SHOVEL, new String[]{"SSS", "SXS", "GTG"});
        add(ToolType.HOE, new String[]{"SSS", "GXG", "GGG"});
    }

    private void add(ToolType type, String[] shape) {
        NamespacedKey key = new NamespacedKey(plugin, "custom_netherite_" + type.id());
        Bukkit.removeRecipe(key); // safe on reload
        ShapedRecipe r = new ShapedRecipe(key, ToolItems.create(type));
        r.shape(shape);
        r.setIngredient('I', Material.NETHERITE_INGOT);
        r.setIngredient('S', Material.NETHERITE_SCRAP);
        r.setIngredient('G', Material.GOLD_INGOT);
        r.setIngredient('T', Material.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
        // Any netherite tool of that type (enchanted/damaged/renamed) is accepted in the center.
        r.setIngredient('X', new RecipeChoice.MaterialChoice(type.material()));
        Bukkit.addRecipe(r);
        recipes.put(key, type);
    }

    public void unregister() {
        recipes.keySet().forEach(Bukkit::removeRecipe);
        recipes.clear();
    }

    /** The custom type this recipe produces, or null if it is not one of ours. */
    public ToolType typeOf(Recipe recipe) {
        return recipe instanceof Keyed k ? recipes.get(k.getKey()) : null;
    }

    public Collection<NamespacedKey> keys() {
        return recipes.keySet();
    }
}
