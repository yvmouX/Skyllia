package fr.euphyllia.skylliaGui.commands;

import fr.euphyllia.skyllia.api.PermissionImp;
import fr.euphyllia.skyllia.api.commands.SubCommandInterface;
import fr.euphyllia.skyllia.configuration.ConfigLoader;
import fr.euphyllia.skylliaGui.SkylliaGui;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class ReloadCommand implements SubCommandInterface {
    private final SkylliaGui pl;

    public ReloadCommand(SkylliaGui pl) {
        this.pl = pl;
    }

    @Override
    public boolean onCommand(@NotNull Plugin plugin, @NotNull CommandSender sender, @NotNull String[] args) {
        Player player = (Player) sender;
        if (!PermissionImp.hasPermission(sender, "skylliagui.admin")) {
            ConfigLoader.language.sendMessage(player, "addons.chat.no-permission");
            return true;
        }

        pl.reloadConfig();
        pl.getMainMenu().create();
        return true;
    }

    @Override
    public @NotNull List<String> onTabComplete(@NotNull Plugin plugin, @NotNull CommandSender sender, @NotNull String[] args) {
        return Collections.emptyList();
    }
}
