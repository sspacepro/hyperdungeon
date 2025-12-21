package org.galaxystudios.dungeonCreate.MythicIntegration;

import io.lumine.mythic.api.mobs.MythicMob;
import io.lumine.mythic.api.skills.placeholders.PlaceholderString;
import io.lumine.mythic.bukkit.events.MythicMobSpawnEvent;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.persistence.PersistentDataType;
import org.galaxystudios.dungeonCreate.hyperdungeon;
import org.galaxystudios.dungeonCreate.LoadPlugin.LoadEntityElements;


import java.util.Map;

public class MythicMobSpawnListener implements Listener {
    @EventHandler
    public void onMythicMobSpawn(MythicMobSpawnEvent event) {
        MythicMob mythicMob = event.getMob().getType();


        String mobName = mythicMob.getInternalName().toUpperCase();
        Map<String, String> elementMap = LoadEntityElements.getInstance().getMobElementMap();

        String element = elementMap.get(mobName);
        if (element == null) {
            return;
        }
        final NamespacedKey key = new NamespacedKey(hyperdungeon.getInstance(), "element");
        Entity entity = event.getMob().getEntity().getBukkitEntity();
        entity.getPersistentDataContainer().set(key, PersistentDataType.STRING, element);

        //Setting each element mob to its own color.
        String colorCode = switch (element) {
            case "Fire" -> "§6";
            case "Water" -> "§b";
            case "Earth" -> "§2";
            case "Air" -> "§f";
            case "Lava" -> "§c";
            case "Space" -> "§5";
            case "Light" -> "§e";
            case "Darkness" -> "§8";
            case "Electric" -> "§e";
            case "Plasma" -> "§d";
            case "Ice" -> "§b";
            case "Metal" -> "§7";
            case "Crystal" -> "§d";
            case "Steam" -> "§f";
            case "Spirit" -> "§3";
            case "Time" -> "§6";
            case "Void" -> "§0";
            case "Toxic" -> "§a";
            case "Illusion" -> "§5";
            case "Mind" -> "§9";
            case "Decay" -> "§2";
            case "Stone" -> "§8";


            default -> null;
        };

        if (colorCode != null) {
            PlaceholderString coloredName = PlaceholderString.of(colorCode + mythicMob.getDisplayName().toString());
            mythicMob.setDisplayName(coloredName);
        }

    }
}

