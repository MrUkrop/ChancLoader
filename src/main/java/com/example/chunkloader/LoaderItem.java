package com.example.chunkloader;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class LoaderItem {

    private final ChunkLoaderPlugin plugin;
    private final NamespacedKey typeKey;

    public static final String VALUE_1X1 = "LOADER_1X1";
    public static final String VALUE_3X3 = "LOADER_3X3";

    public LoaderItem(ChunkLoaderPlugin plugin) {
        this.plugin = plugin;
        this.typeKey = new NamespacedKey(plugin, "loader_type");
    }

    public NamespacedKey getTypeKey() { return typeKey; }

    public ItemStack createLoader(boolean is3x3) {
        Material mat;
        try {
            mat = Material.valueOf(plugin.getConfig().getString("loader-block", "CHORUS_FLOWER"));
        } catch (IllegalArgumentException e) {
            mat = Material.CHORUS_FLOWER;
        }

        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();

        String name = is3x3 ? "Прогрузчик чанков 3×3" : "Прогрузчик чанков 1×1";
        meta.displayName(Component.text(name, NamedTextColor.AQUA)
                .decoration(TextDecoration.ITALIC, false)
                .decoration(TextDecoration.BOLD, true));

        meta.lore(List.of(
                Component.text(is3x3 ? "Держит 9 чанков загруженными" : "Держит 1 чанк загруженным",
                        NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false),
                Component.text("Спавнеры, фермы и редстоун работают", NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),
                Component.empty(),
                Component.text("▶ Поставьте блок, чтобы активировать", NamedTextColor.GREEN)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        // Переливающийся эффект без зачарований
        meta.setEnchantmentGlintOverride(true);

        meta.getPersistentDataContainer().set(typeKey, PersistentDataType.STRING,
                is3x3 ? VALUE_3X3 : VALUE_1X1);

        item.setItemMeta(meta);
        return item;
    }

    public boolean isLoader(ItemStack item) {
        return getLoaderType(item) != null;
    }

    public String getLoaderType(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        return item.getItemMeta().getPersistentDataContainer().get(typeKey, PersistentDataType.STRING);
    }
}
