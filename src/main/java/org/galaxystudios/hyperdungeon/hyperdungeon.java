package org.galaxystudios.hyperdungeon;

import org.galaxystudios.hyperdungeon.LoadPlugin.*;
import org.galaxystudios.hyperdungeon.MythicIntegration.MythicMobSpawnListener;
import org.mineacademy.fo.plugin.SimplePlugin;

public final class hyperdungeon extends SimplePlugin {

    @Override
    public void onPluginStart() {

        //Listeners
        getServer().getPluginManager().registerEvents(new MythicMobSpawnListener(), this);

        //commands


        //Loading classes
        LoadEntityElements.getInstance().load();






        //Files
        // Only for development: ensures default config files are present
        saveResource("EntityElements.yml", true);

    }

    @Override
    public void onPluginStop() {
        // Plugin shutdown logic
    }

    public void onPluginReload() {
        LoadEntityElements.getInstance().load();



    }
}
