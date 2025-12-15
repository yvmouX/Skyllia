package fr.euphyllia.skylliaGui;

import dev.triumphteam.gui.TriumphGui;
import fr.euphyllia.skyllia.api.SkylliaAPI;
import fr.euphyllia.skylliaGui.commands.OpenCommand;
import fr.euphyllia.skylliaGui.commands.ReloadCommand;
import fr.euphyllia.skylliaGui.gui.MainMenu;
import fr.euphyllia.skylliaGui.handler.CommandHandler;
import org.bukkit.plugin.java.JavaPlugin;

public class SkylliaGui extends JavaPlugin {
    private CommandHandler commandHandler;
    private MainMenu mainMenu;

    public CommandHandler getCommandHandler() {
        return commandHandler;
    }

    public MainMenu getMainMenu() {
        return mainMenu;
    }

    @Override
    public void onEnable() {
        commandHandler = new CommandHandler(this);
        TriumphGui.init(this);

        mainMenu = new MainMenu(this);
        mainMenu.create();

        SkylliaAPI.registerCommands(new OpenCommand(this), "gui");
        SkylliaAPI.registerAdminCommands(new ReloadCommand(this), "guireload");
    }

    @Override
    public void onDisable() {
        // pass
    }
}
