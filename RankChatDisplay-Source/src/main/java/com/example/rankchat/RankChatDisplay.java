package com.example.rankchat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import io.papermc.paper.event.player.AsyncChatEvent;

import java.util.Map;

public final class RankChatDisplay extends JavaPlugin implements Listener {
    private record Rank(String label, NamedTextColor color) {}

    private static final Map<String, Rank> RANKS = Map.ofEntries(
        Map.entry("0Owner", new Rank("Owner", NamedTextColor.RED)),
        Map.entry("1Admin", new Rank("Admin", NamedTextColor.GREEN)),
        Map.entry("2Dev", new Rank("Dev", NamedTextColor.GOLD)),
        Map.entry("2Developer", new Rank("Developer", NamedTextColor.GOLD)),
        Map.entry("3Mod", new Rank("Mod", NamedTextColor.AQUA)),
        Map.entry("3Moderator", new Rank("Moderator", NamedTextColor.AQUA)),
        Map.entry("4Supporter", new Rank("Supporter", NamedTextColor.YELLOW)),
        Map.entry("5Creator", new Rank("Creator", NamedTextColor.AQUA)),
        Map.entry("6YouTube", new Rank("YouTube", NamedTextColor.RED)),
        Map.entry("7Twitch", new Rank("Twitch", NamedTextColor.DARK_PURPLE)),
        Map.entry("8MVP+", new Rank("MVP+", NamedTextColor.LIGHT_PURPLE)),
        Map.entry("9MVP", new Rank("MVP", NamedTextColor.LIGHT_PURPLE)),
        Map.entry("aVIP", new Rank("VIP", NamedTextColor.GOLD)),
        Map.entry("bMember", new Rank("Member", NamedTextColor.GRAY))
    );

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("Using existing Rank System scoreboard teams; no ranks are created.");
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        Player player = event.getPlayer();
        Team team = findTeam(player);
        Rank rank = team == null ? RANKS.get("bMember") : RANKS.getOrDefault(team.getName(), RANKS.get("bMember"));

        event.renderer((source, displayName, message, viewer) ->
            Component.text(rank.label(), rank.color())
                .append(Component.text(": ", NamedTextColor.GRAY))
                .append(Component.text(source.getName(), NamedTextColor.WHITE))
                .append(Component.text(": ", NamedTextColor.GRAY))
                .append(message)
        );
    }

    private Team findTeam(Player player) {
        Scoreboard playerBoard = player.getScoreboard();
        Team team = playerBoard.getEntryTeam(player.getName());
        if (team != null) return team;

        Scoreboard mainBoard = getServer().getScoreboardManager().getMainScoreboard();
        return mainBoard.getEntryTeam(player.getName());
    }
}
