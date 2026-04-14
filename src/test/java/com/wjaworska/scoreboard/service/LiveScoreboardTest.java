package com.wjaworska.scoreboard.service;

import com.wjaworska.scoreboard.domain.Game;
import com.wjaworska.scoreboard.infrastructure.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LiveScoreboardTest {

    @Mock
    private GameRepository gameRepository;

    @InjectMocks
    private LiveScoreboard liveScoreboard;

    @Test
    void shouldGenerateEmptySummaryOfGames() {
        when(gameRepository.getAllGames()).thenReturn(Collections.emptyList());

        var summary = liveScoreboard.getGamesSummary();

        assertThat(summary).isEmpty();
    }

    @Test
    void shouldGenerateSummaryOnlyForGamesInProgress() {
        var gameMexCan = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        var gameSpaBra = new Game("Spain", "Brazil", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        var gameGerFra = new Game("Germany", "France", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        gameMexCan.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameGerFra.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        when(gameRepository.getAllGames()).thenReturn(List.of(gameMexCan, gameSpaBra, gameGerFra));

        var summary = liveScoreboard.getGamesSummary();

        assertThat(summary).containsOnly(gameMexCan, gameGerFra);
    }

    @Test
    void shouldGenerateSummaryWithCorrectOrder() {
        var gameMexCan = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:01:00Z"));
        var gameSpaBra = new Game("Spain", "Brazil", OffsetDateTime.parse("2026-01-10T10:02:00Z"));
        var gameGerFra = new Game("Germany", "France", OffsetDateTime.parse("2026-01-10T10:03:00Z"));
        var gameUruIta = new Game("Uruguay", "Italy", OffsetDateTime.parse("2026-01-10T10:04:00Z"));
        var gameArgAus = new Game("Argentina", "Australia", OffsetDateTime.parse("2026-01-10T10:05:00Z"));
        gameMexCan.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameMexCan.updateScore(0, 5);
        gameSpaBra.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameSpaBra.updateScore(10, 2);
        gameGerFra.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameGerFra.updateScore(2, 2);
        gameUruIta.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameUruIta.updateScore(6, 6);
        gameArgAus.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        gameArgAus.updateScore(3, 1);
        when(gameRepository.getAllGames()).thenReturn(List.of(gameMexCan, gameSpaBra, gameGerFra, gameUruIta, gameArgAus));

        var summary = liveScoreboard.getGamesSummary();

        assertThat(summary).containsExactly(gameUruIta, gameSpaBra, gameMexCan, gameArgAus, gameGerFra);
    }

    @Test
    void shouldStartCorrectGame() {
        var startTime = OffsetDateTime.parse("2026-01-10T11:00:00Z");
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.of(game));

        var startedGame = liveScoreboard.startGame("Mexico", "Canada", startTime);

        assertThat(startedGame).isEqualTo(game);
        assertThat(startedGame.getStartedAt()).isEqualTo(startTime);
    }

    @Test
    void shouldThrowErrorWhenStartedGameNotFound() {
        var startTime = OffsetDateTime.parse("2026-01-10T11:00:00Z");
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.empty());

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.startGame("Mexico", "Canada", startTime)
                ).withMessageContaining("Game does not exist");
    }

    @Test
    void shouldThrowErrorWhenStartTimeNotProvided() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.startGame("Mexico", "Canada", null)
                ).withMessageContaining("Datetime cannot be empty");
    }

    @ParameterizedTest
    @NullAndEmptySource
    void shouldThrowErrorWhenTeamNameNotProvided(String teamName) {
        var startTime = OffsetDateTime.parse("2026-01-10T11:00:00Z");

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.startGame(teamName, "Canada", startTime)
                ).withMessageContaining("Team name cannot be empty");
    }

    @Test
    void shouldFinishCorrectGame() {
        var finishTime = OffsetDateTime.parse("2026-01-10T12:30:00Z");
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.of(game));

        var finishedGame = liveScoreboard.finishGame("Mexico", "Canada", finishTime);

        assertThat(finishedGame).isEqualTo(game);
        assertThat(finishedGame.getFinishedAt()).isEqualTo(finishTime);
    }

    @Test
    void shouldThrowErrorWhenFinishedGameNotFound() {
        var finishTime = OffsetDateTime.parse("2026-01-10T12:30:00Z");
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.empty());

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.finishGame("Mexico", "Canada", finishTime)
                ).withMessageContaining("Game does not exist");
    }

    @Test
    void shouldThrowErrorWhenFinishTimeNotProvided() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.finishGame("Mexico", "Canada", null)
                ).withMessageContaining("Datetime cannot be empty");
    }

    @Test
    void shouldUpdateScoreOfAGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.of(game));

        var actualGame = liveScoreboard.updateScore("Mexico", "Canada", 0, 1);

        assertThat(actualGame).isEqualTo(game);
        assertThat(actualGame.getHomeTeamScore()).isZero();
        assertThat(actualGame.getAwayTeamScore()).isOne();
    }

    @Test
    void shouldThrowErrorWhenUpdatedGameNotFound() {
        when(gameRepository.findGame("Mexico", "Canada")).thenReturn(Optional.empty());

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                        liveScoreboard.updateScore("Mexico", "Canada", 0, 1)
                ).withMessageContaining("Game does not exist");
    }

}