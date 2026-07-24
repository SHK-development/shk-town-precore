package kr.shkworld.shktown;

import org.bukkit.plugin.java.JavaPlugin;

public class SHKTown extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("SHK TOWN Pre-core Enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("SHK TOWN Pre-core Disabled");
    }
}