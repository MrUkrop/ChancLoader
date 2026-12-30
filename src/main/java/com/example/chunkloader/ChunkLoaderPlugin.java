package com.example.chunkloader;

import org.bukkit.plugin.java.JavaPlugin;

public class ChunkLoaderPlugin extends JavaPlugin {

    private static ChunkLoaderPlugin instance;
    private LoaderItem loaderItem;
    private LoaderManager loaderManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        loaderItem = new LoaderItem(this);
        loaderManager = new LoaderManager(this);

        loaderManager.loadActiveLoaders();

        getCommand("chunkloader").setExecutor(new ChunkLoaderCommand(this));
        getServer().getPluginManager().registerEvents(new LoaderListener(this), this);

        getLogger().info("ChunkLoader включён.");
    }

    public static ChunkLoaderPlugin getInstance() { return instance; }
    public LoaderItem getLoaderItem() { return loaderItem; }
    public LoaderManager getLoaderManager() { return loaderManager; }
}
