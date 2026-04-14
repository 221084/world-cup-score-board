package com.wjaworska.scoreboard.infrastructure;

import com.wjaworska.scoreboard.domain.Game;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class InMemoryGameRepository implements GameRepository {

    private final HashMap<String, Game> games = new HashMap<>();

    public void addGame(Game game) {
        var key = key(game.getHomeTeam(), game.getAwayTeam());
        games.put(key, game);
    }

    public List<Game> getAllGames() {
        return games.values().stream().toList();
    }

    public Optional<Game> findGame(String homeTeam, String awayTeam) {
        var key = key(homeTeam, awayTeam);
        return Optional.ofNullable(games.get(key));
    }

    private String key(String homeTeam, String awayTeam) {
        return "%s|%s".formatted(homeTeam, awayTeam);
    }
}
