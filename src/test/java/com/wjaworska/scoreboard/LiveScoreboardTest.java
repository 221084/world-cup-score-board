package com.wjaworska.scoreboard;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LiveScoreboardTest {

    @Mock
    private InMemoryGameRepository gameRepository;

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
        var gameMexCan = new Game("Mexico", "Canada");
        var gameSpaBra = new Game("Spain", "Brazil");
        var gameGerFra = new Game("Germany", "France");
        gameMexCan.start();
        gameGerFra.start();
        when(gameRepository.getAllGames()).thenReturn(List.of(gameMexCan, gameSpaBra, gameGerFra));

        var summary = liveScoreboard.getGamesSummary();

        assertThat(summary).containsOnly(gameMexCan, gameGerFra);
    }

    @Test
    void shouldGenerateSummaryWithCorrectOrder() {
        var gameMexCan = new Game("Mexico", "Canada");
        var gameSpaBra = new Game("Spain", "Brazil");
        var gameGerFra = new Game("Germany", "France");
        var gameUruIta = new Game("Uruguay", "Italy");
        var gameArgAus = new Game("Argentina", "Australia");
        gameMexCan.start();
        gameMexCan.updateScore(0, 5);
        gameSpaBra.start();
        gameSpaBra.updateScore(10, 2);
        gameGerFra.start();
        gameGerFra.updateScore(2, 2);
        gameUruIta.start();
        gameUruIta.updateScore(6, 6);
        gameArgAus.start();
        gameArgAus.updateScore(3, 1);

        when(gameRepository.getAllGames()).thenReturn(List.of(gameMexCan, gameSpaBra, gameGerFra, gameUruIta, gameArgAus));

        var summary = liveScoreboard.getGamesSummary();

        assertThat(summary).containsExactly(gameUruIta, gameSpaBra, gameMexCan, gameArgAus, gameGerFra);
    }

}