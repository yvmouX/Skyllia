package fr.euphyllia.skylliaGui.util;

import fr.euphyllia.skylliaGui.SkylliaGui;

import java.io.File;

public class GUIUtil {
    public static File existMenuFile(SkylliaGui plugin, String fileName) {
        File dataFolder = plugin.getDataFolder();
        File menuDir = new File(dataFolder, "menu");
        if (!menuDir.exists()) {
            boolean created = menuDir.mkdirs();
            plugin.getLogger().warning("Menu directory not found, creating: " + (created ? "Success" : "Failed"));
        }
        File file = new File(menuDir, fileName + ".yml");
        if (!file.exists()) {
            plugin.saveResource("menu/" + fileName + ".yml", false);
            plugin.getLogger().warning("File not found, created");
        }
        return file;
    }
}
