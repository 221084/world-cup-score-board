package com.wjaworska.scoreboard;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

class GameTest {

    @Test
    void shouldStartGameWithInitialZeroScore() {
        var game = new Game("Mexico", "Canada");

        game.start();

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isZero();
        assertThat(game.getStartedAt()).isNotNull();
    }

    @Test
    void shouldUpdateGameWithCorrectScore() {
        var game = new Game("Mexico", "Canada");
        game.start();

        game.updateScore(0, 1);

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isEqualTo(1);
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreForUnstartedGame() {
        var game = new Game("Mexico", "Canada");

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> {
                    game.updateScore(0, 1);
                }).withMessageContaining("Cannot update score of a game which has not been started");
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreWithLowerValue() {
        var game = new Game("Mexico", "Canada");
        game.start();
        game.updateScore(0, 1);

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> {
                    game.updateScore(0, 0);
                }).withMessageContaining("Cannot update score as it cannot decrease");
    }

    @Test
    void shouldThrowErrorWhenScoreIsNegative() {
        var game = new Game("Mexico", "Canada");
        game.start();

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> {
                    game.updateScore(-1, 0);
                }).withMessageContaining("Cannot update score to negative value");
    }
}
