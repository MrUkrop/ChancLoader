package com.example.chunkloader;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ChunkLoaderCommand implements CommandExecutor {

    private final ChunkLoaderPlugin plugin;

    public ChunkLoaderCommand(ChunkLoaderPlugin plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("chunkloader.admin")) {
            sender.sendMessage(Component.text("Недостаточно прав.", NamedTextColor.RED));
            return true;
        }

        if (args.length < 3 || !args[0].equalsIgnoreCase("give")) {
            sender.sendMessage(Component.text("Использование: /chunkloader give <игрок> <1x1|3x3>", NamedTextColor.YELLOW));
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(Component.text("Игрок не найден.", NamedTextColor.RED));
            return true;
        }

        boolean is3x3 = args[2].equalsIgnoreCase("3x3") || args[2].equalsIgnoreCase("3");
        ItemStack item = plugin.getLoaderItem().createLoader(is3x3);

        if (target.getInventory().firstEmpty() == -1) {
            target.getWorld().dropItemNaturally(target.getLocation(), item);
        } else {
            target.getInventory().addItem(item);
        }

        target.sendMessage(Component.text("Получен прогрузчик чанков " + (is3x3 ? "3×3" : "1×1"), NamedTextColor.GREEN));
        sender.sendMessage(Component.text("Выдан прогрузчик игроку " + target.getName(), NamedTextColor.GREEN));
        return true;
    }
}
