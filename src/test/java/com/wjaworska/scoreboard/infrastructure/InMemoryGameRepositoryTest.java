package com.wjaworska.scoreboard.infrastructure;

import com.wjaworska.scoreboard.domain.Game;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryGameRepositoryTest {

    @Test
    void shouldReturnNoGamesWhenEmptyStore() {
        var inMemoryGameRepository = new InMemoryGameRepository();

        var games = inMemoryGameRepository.getAllGames();

        assertThat(games).isEmpty();
    }

    @Test
    void shouldReturnOneAddedGame() {
        var inMemoryGameRepository = new InMemoryGameRepository();
        var game = new Game("Poland", "Spain", OffsetDateTime.now());
        inMemoryGameRepository.addGame(game);

        var games = inMemoryGameRepository.getAllGames();

        assertThat(games).hasSize(1);
        assertThat(game.getHomeTeam()).isEqualTo("Poland");
        assertThat(game.getAwayTeam()).isEqualTo("Spain");
    }

    @Test
    void shouldFindCorrectGameByTeamNames() {
        var inMemoryGameRepository = new InMemoryGameRepository();
        var gamePolSpa = new Game("Poland", "Spain", OffsetDateTime.now());
        var gameGerFra = new Game("Germany", "France", OffsetDateTime.now());
        inMemoryGameRepository.addGame(gamePolSpa);
        inMemoryGameRepository.addGame(gameGerFra);

        var game = inMemoryGameRepository.findGame("Germany", "France");

        assertThat(game).isPresent();
        assertThat(game).contains(gameGerFra);
    }

    @Test
    void shouldReturnEmptyWhenGameNotFound() {
        var inMemoryGameRepository = new InMemoryGameRepository();
        var gamePolSpa = new Game("Poland", "Spain", OffsetDateTime.now());
        inMemoryGameRepository.addGame(gamePolSpa);

        var game = inMemoryGameRepository.findGame("Germany", "France");

        assertThat(game).isEmpty();
    }

}