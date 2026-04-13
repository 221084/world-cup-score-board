package com.wjaworska.scoreboard;

import org.junit.jupiter.api.Test;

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
        var game = new Game("Poland", "Spain");

        inMemoryGameRepository.addGame(game);

        var games = inMemoryGameRepository.getAllGames();
        assertThat(games).hasSize(1);
        assertThat(game.getHomeTeam()).isEqualTo("Poland");
        assertThat(game.getAwayTeam()).isEqualTo("Spain");
    }

}