package com.wjaworska.scoreboard.service;

import com.wjaworska.scoreboard.domain.Game;
import com.wjaworska.scoreboard.infrastructure.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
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

}