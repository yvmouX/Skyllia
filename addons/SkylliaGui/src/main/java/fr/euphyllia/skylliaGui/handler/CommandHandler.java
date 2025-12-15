package fr.euphyllia.skylliaGui.handler;

import fr.euphyllia.skylliaGui.SkylliaGui;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class CommandHandler {
    private final SkylliaGui plugin;

    public CommandHandler(SkylliaGui plugin) {
        this.plugin = plugin;
    }

    private static final Map<String, String[]> PREFIX_MAP = new HashMap<>();

    static {
        PREFIX_MAP.put("info", new String[]{"[info]"});
        PREFIX_MAP.put("back", new String[]{"[back]"});
        PREFIX_MAP.put("bank", new String[]{"[bank]"});
        PREFIX_MAP.put("member", new String[]{"[member]"});
        PREFIX_MAP.put("challenge", new String[]{"[challenge]"});
        PREFIX_MAP.put("chat", new String[]{"[chat]"});
        PREFIX_MAP.put("warp", new String[]{"[warp]"});
        PREFIX_MAP.put("setting", new String[]{"[setting]"});
        PREFIX_MAP.put("close", new String[]{"[close]"});
        PREFIX_MAP.put("op", new String[]{"[op]", "[o]"});
        PREFIX_MAP.put("player", new String[]{"[player]", "[p]"});
        PREFIX_MAP.put("console", new String[]{"[console]", "[c]"});
    }

    public void executeCommandWithPrefix(String command, Player player) {
        command = command.trim();
        if (command.isEmpty()) return;

        String prefixType = "default";
        String matchedPrefix = null;
        String processedCommand = command;

        for (Map.Entry<String, String[]> entry : PREFIX_MAP.entrySet()) {
            String type = entry.getKey();
            String[] prefixes = entry.getValue();
            for (String prefix : prefixes) {
                if (command.startsWith(prefix)) {
                    prefixType = type;
                    matchedPrefix = prefix;
                    processedCommand = command.substring(prefix.length()).trim();
                    break;
                }
            }
            if (matchedPrefix != null) {
                break;
            }
        }
        
        switch (prefixType) {
            case "info":
                executeAsPlayer("is info", player);
                break;
            case "back":
                executeAsPlayer("is home", player);
                break;
            case "bank":
                // open bank menu
                break;
            case "member":
                // open member menu
                break;
            case "challenge":
                executeAsPlayer("is challenge", player);
                break;
            case "chat":
                executeAsPlayer("is chat", player);
                break;
            case "warp":
                // open warp menu
                break;
            case "setting":
                // open setting menu
                break;
            case "close":
                plugin.getMainMenu().close(player);
                break;
            case "op":
                executeAsOp(processedCommand, player);
                break;
            case "player":
                executeAsPlayer(processedCommand, player);
                break;
            case "console":
                executeAsConsole(processedCommand, player);
                break;
            case "default":
            default:
                executeAsPlayer(command, player);
                break;
        }
    }

    private void executeAsOp(String command, Player player) {
        if (command.contains("{player}")) {
            command = command.replace("{player}", player.getName());
        }
        boolean wasOp = player.isOp();
        try {
            player.setOp(true);
            player.performCommand(command);
        } finally {
            player.setOp(wasOp);
        }
    }

    private void executeAsPlayer(String command, Player player) {
        if (command.contains("{player}")) {
            command = command.replace("{player}", player.getName());
        }
        String finalCommand = command;
        player.getScheduler().run(plugin, scheduledTask -> {
            player.performCommand(finalCommand);
        }, null);
    }

    private void executeAsConsole(String command, Player player) {
        if (command.contains("{player}")) {
            command = command.replace("{player}", player.getName());
        }
        String finalCommand = command;
        player.getScheduler().run(plugin, scheduledTask -> {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), finalCommand);
        }, null);
    }
}
