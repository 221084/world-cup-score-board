package com.wjaworska.scoreboard.service;

import com.wjaworska.scoreboard.domain.Game;
import com.wjaworska.scoreboard.infrastructure.GameRepository;
import com.wjaworska.scoreboard.infrastructure.InMemoryGameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LiveScoreboardIntegrationTest {

    private LiveScoreboard liveScoreboard;
    private GameRepository gameRepository;

    @BeforeEach
    void setUp() {
        gameRepository = new InMemoryGameRepository();
        liveScoreboard = new LiveScoreboard(gameRepository);
    }

    @Test
    void shouldMaintainGameStateAndReturnCorrectSummary() {
        var gameMexCan = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:01:00Z"));
        var gameSpaBra = new Game("Spain", "Brazil", OffsetDateTime.parse("2026-01-10T10:02:00Z"));
        var gameGerFra = new Game("Germany", "France", OffsetDateTime.parse("2026-01-10T10:03:00Z"));

        gameRepository.addGame(gameMexCan);
        gameRepository.addGame(gameSpaBra);
        gameRepository.addGame(gameGerFra);

        liveScoreboard.startGame("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        liveScoreboard.updateScore("Mexico", "Canada", 0, 1);

        liveScoreboard.startGame("Spain", "Brazil", OffsetDateTime.parse("2026-01-10T12:00:00Z"));
        liveScoreboard.updateScore("Spain", "Brazil", 1, 0);

        assertSummary(liveScoreboard.getGamesSummary(), List.of(
                "Spain 1 - Brazil 0",
                "Mexico 0 - Canada 1")
        );

        liveScoreboard.startGame("Germany", "France", OffsetDateTime.parse("2026-01-10T13:00:00Z"));
        liveScoreboard.updateScore("Germany", "France", 1, 0);

        liveScoreboard.updateScore("Mexico", "Canada", 0, 2);

        assertSummary(liveScoreboard.getGamesSummary(), List.of(
                "Mexico 0 - Canada 2",
                "Germany 1 - France 0",
                "Spain 1 - Brazil 0")
        );

        liveScoreboard.finishGame("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T14:00:00Z"));

        assertSummary(liveScoreboard.getGamesSummary(), List.of(
                "Germany 1 - France 0",
                "Spain 1 - Brazil 0")
        );
    }

    private void assertSummary(List<Game> summary, List<String> expectedRows) {
        assertThat(summary).hasSameSizeAs(expectedRows)
                .extracting(game -> "%s %s - %s %s".formatted(game.getHomeTeam(), game.getHomeTeamScore(), game.getAwayTeam(), game.getAwayTeamScore()))
                .containsExactly(expectedRows.toArray(new String[0]));
    }
}
