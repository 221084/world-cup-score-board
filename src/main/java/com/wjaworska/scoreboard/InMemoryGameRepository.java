package com.wjaworska.scoreboard;

import java.util.ArrayList;
import java.util.List;

public class InMemoryGameRepository {

    private final List<Game> games = new ArrayList<>();

    public void addGame(Game game) {
        games.add(game);
    }

    public List<Game> getAllGames() {
        return games;
    }

}
