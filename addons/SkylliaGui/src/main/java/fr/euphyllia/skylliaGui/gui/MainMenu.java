package fr.euphyllia.skylliaGui.gui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import fr.euphyllia.skylliaGui.util.GUIUtil;
import fr.euphyllia.skylliaGui.SkylliaGui;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainMenu {
    private final SkylliaGui plugin;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private Gui gui;

    public MainMenu(SkylliaGui plugin) {
        this.plugin = plugin;
    }

    public void open(Player player) {
        if (gui == null) return;
        player.getScheduler().run(plugin, scheduledTask -> gui.open(player), null);
    }

    public void close(Player player) {
        if (gui == null) return;
        player.getScheduler().run(plugin, scheduledTask -> gui.close(player), null);
    }

    public void create() {
        File file = GUIUtil.existMenuFile(plugin, "main");

        YamlConfiguration yml = YamlConfiguration.loadConfiguration(file);
        String displayName = yml.getString("displayName", "Skyllia");
        List<String> layout = yml.getStringList("layout");
        if (layout.isEmpty()) {
            return;
        }
        int rows = Math.min(layout.size(), 6);
        gui = Gui.gui()
                .title(miniMessage.deserialize(displayName))
                .rows(rows)
                .disableAllInteractions()
                .create();

        Map<String, GuiItem> items = new HashMap<>();
        for (String key : yml.getKeys(false)) {
            if ("displayName".equalsIgnoreCase(key) || "layout".equalsIgnoreCase(key)) continue;
            String mat = yml.getString(key + ".material", "WHITE_STAINED_GLASS_PANE");
            String name = yml.getString(key + ".name", "");
            List<String> lore = yml.getStringList(key + ".lore");
            List<String> commands = yml.getStringList(key + ".command");
            items.put(key, buildItem(mat, name, lore, commands));
        }

        for (int r = 0; r < rows; r++) {
            String rowDef = layout.get(r);
            int col = 1;
            for (int i = 0; i < rowDef.length() && col <= 9; i++) {
                char ch = rowDef.charAt(i);
                if (ch == '`') {
                    int end = rowDef.indexOf('`', i + 1);
                    if (end == -1) break;
                    String token = rowDef.substring(i + 1, end);
                    GuiItem it = items.get(token);
                    if (it != null) {
                        gui.setItem(r + 1, col, it);
                        col++;
                    }
                    i = end;
                } else {
                    String token = String.valueOf(ch);
                    GuiItem it = items.get(token);
                    if (it != null) {
                        gui.setItem(r + 1, col, it);
                        col++;
                    } else {
                        col++;
                    }
                }
            }
        }
    }

    private GuiItem buildItem(String materialName, String name, List<String> lore, List<String> commands) {
        Material mat = Material.matchMaterial(materialName);
        if (mat == null) mat = Material.GLASS_PANE;
        ItemBuilder builder = ItemBuilder.from(mat);
        if (name != null && !name.isEmpty()) {
            builder.name(miniMessage.deserialize(name));
        }
        if (lore != null && !lore.isEmpty()) {
            List<Component> components = new ArrayList<>();
            for (String l : lore) {
                components.add(miniMessage.deserialize(l));
            }
            builder.lore(components);
        }
        if (commands == null || commands.isEmpty()) {
            return builder.asGuiItem();
        }
        return builder.asGuiItem(event -> {
            if (!(event.getWhoClicked() instanceof Player p)) return;
            for (String cmd : commands) {
                plugin.getCommandHandler().executeCommandWithPrefix(cmd, p);
            }
        });
    }
}
