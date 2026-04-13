package com.wjaworska.scoreboard;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryGameRepository {

    private final List<Game> games = new ArrayList<>();

    public void addGame(Game game) {
        games.add(game);
    }

    public List<Game> getAllGames() {
        return games;
    }

    public Optional<Game> findGame(String homeTeam, String awayTeam) {
        return games.stream()
                .filter(g -> g.getHomeTeam().equals(homeTeam) && g.getAwayTeam().equals(awayTeam))
                .findFirst();
    }

}
