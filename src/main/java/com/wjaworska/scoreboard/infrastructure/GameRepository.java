package com.wjaworska.scoreboard.infrastructure;

import com.wjaworska.scoreboard.domain.Game;

import java.util.List;
import java.util.Optional;

public interface GameRepository {

    void addGame(Game game);

    List<Game> getAllGames();

    Optional<Game> findGame(String homeTeam, String awayTeam);
}
