package com.wjaworska.scoreboard;

import java.util.Comparator;
import java.util.List;

public class LiveScoreboard {

    private final InMemoryGameRepository gameRepository;

    public LiveScoreboard(InMemoryGameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getGamesSummary() {
        return gameRepository.getAllGames().stream()
                .filter(Game::isInProgress)
                .sorted(totalScoreComparator())
                .toList();
    }

    private Comparator<Game> totalScoreComparator() {
        return Comparator.comparingInt(Game::getTotalScore).reversed()
                .thenComparing(Comparator.comparing(Game::getCreatedAt).reversed());
    }

}
