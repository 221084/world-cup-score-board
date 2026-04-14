package com.wjaworska.scoreboard.service;

import com.wjaworska.scoreboard.domain.Game;
import com.wjaworska.scoreboard.infrastructure.GameRepository;

import java.util.Comparator;
import java.util.List;

public class LiveScoreboard {

    private static final Comparator<Game> TOTAL_SCORE_COMPARATOR = Comparator.comparingInt(Game::getTotalScore).reversed()
            .thenComparing(Comparator.comparing(Game::getCreatedAt).reversed());
    private final GameRepository gameRepository;

    public LiveScoreboard(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getGamesSummary() {
        return gameRepository.getAllGames().stream()
                .filter(Game::isInProgress)
                .sorted(TOTAL_SCORE_COMPARATOR)
                .toList();
    }

}
