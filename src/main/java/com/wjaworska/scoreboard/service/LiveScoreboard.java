package com.wjaworska.scoreboard.service;

import com.wjaworska.scoreboard.domain.Game;
import com.wjaworska.scoreboard.infrastructure.GameRepository;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;

import static java.util.Objects.isNull;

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

    public Game startGame(String homeTeam, String awayTeam, OffsetDateTime startTime) {
        validateTeamsProvided(homeTeam, awayTeam);
        validateDateTimeProvided(startTime);
        var game = retrieveGame(homeTeam, awayTeam);
        game.start(startTime);
        return game;
    }

    public Game finishGame(String homeTeam, String awayTeam, OffsetDateTime finishTime) {
        validateTeamsProvided(homeTeam, awayTeam);
        validateDateTimeProvided(finishTime);
        var game = retrieveGame(homeTeam, awayTeam);
        game.finish(finishTime);
        return game;
    }

    public Game updateScore(String homeTeam, String awayTeam, int homeTeamScore, int awayTeamScore) {
        validateTeamsProvided(homeTeam, awayTeam);
        var game = retrieveGame(homeTeam, awayTeam);
        game.updateScore(homeTeamScore, awayTeamScore);
        return game;
    }

    private Game retrieveGame(String homeTeam, String awayTeam) {
        return gameRepository.findGame(homeTeam, awayTeam)
                .orElseThrow(() -> new IllegalArgumentException("Game does not exist"));
    }

    private void validateTeamsProvided(String homeTeam, String awayTeam) {
        validateTeamProvided(homeTeam);
        validateTeamProvided(awayTeam);
    }

    private void validateTeamProvided(String teamName) {
        if (isNull(teamName) || teamName.isBlank()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
    }

    private void validateDateTimeProvided(OffsetDateTime dateTime) {
        if (isNull(dateTime)) {
            throw new IllegalArgumentException("Datetime cannot be empty");
        }
    }
}
