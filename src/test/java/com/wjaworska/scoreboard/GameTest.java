package com.wjaworska.scoreboard;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameTest {

    @Test
    void shouldStartGameWithInitialZeroScore() {
        var game = new Game("Mexico", "Canada");

        game.start();

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isZero();
        assertThat(game.getStartedAt()).isNotNull();
    }
}
