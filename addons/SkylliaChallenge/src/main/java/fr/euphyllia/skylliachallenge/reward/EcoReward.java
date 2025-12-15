package fr.euphyllia.skylliachallenge.reward;

import fr.euphyllia.skyllia.api.skyblock.Island;
import fr.euphyllia.skylliachallenge.api.reward.ChallengeReward;
import fr.euphyllia.skylliachallenge.challenge.Challenge;
import net.kyori.adventure.text.Component;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Locale;

public record EcoReward(Number amount) implements ChallengeReward {

    @Override
    public void apply(Player player, Island island, Challenge challenge) {
        Economy eco = getEco();
        if (eco == null) return;
        eco.depositPlayer(player, amount.doubleValue());
    }

    private Economy getEco() {
        if (Bukkit.getPluginManager().getPlugin("Vault") == null) return null;
        var rsp = Bukkit.getServicesManager().getRegistration(Economy.class);
        return rsp == null ? null : rsp.getProvider();
    }

    @Override
    public Component getDisplay(Locale locale) {
        return null;
    }
}
