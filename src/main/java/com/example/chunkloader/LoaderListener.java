package com.example.chunkloader;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.inventory.ItemStack;

public class LoaderListener implements Listener {

    private final ChunkLoaderPlugin plugin;

    public LoaderListener(ChunkLoaderPlugin plugin) { this.plugin = plugin; }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        String type = plugin.getLoaderItem().getLoaderType(item);
        if (type == null) return;

        Block block = event.getBlockPlaced();
        plugin.getLoaderManager().activate(block, type);

        if (LoaderItem.VALUE_3X3.equals(type)) {
            event.getPlayer().sendMessage(Component.text("Прогрузчик 3×3 установлен. 9 чанков загружены.", NamedTextColor.GREEN));
        } else {
            event.getPlayer().sendMessage(Component.text("Прогрузчик 1×1 установлен. Чанк загружен.", NamedTextColor.GREEN));
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (!plugin.getLoaderManager().isLoader(block)) return;

        event.setDropItems(false);
        String type = plugin.getLoaderManager().getType(block);
        plugin.getLoaderManager().deactivate(block);

        boolean is3x3 = LoaderItem.VALUE_3X3.equals(type);
        block.getWorld().dropItemNaturally(block.getLocation(),
                plugin.getLoaderItem().createLoader(is3x3));

        event.getPlayer().sendMessage(Component.text("Прогрузчик снят. Чанк выгружен.", NamedTextColor.RED));
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (event.getSpawnReason() != CreatureSpawnEvent.SpawnReason.NATURAL) return;

        if (plugin.getLoaderManager().hasLoaderInChunk(event.getLocation())) {
            event.setCancelled(true);
        }
    }
}
