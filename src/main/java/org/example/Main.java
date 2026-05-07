package org.example;

import cn.nukkit.plugin.PluginBase;

public class Main extends PluginBase {

    @Override
    public void onLoad() {
        this.getLogger().info("loading");
    }

    @Override
    public void onEnable() {
        this.getLogger().info("enabled");
    }

    @Override
    public void onDisable() {
        this.getLogger().info("disabled");
    }
}