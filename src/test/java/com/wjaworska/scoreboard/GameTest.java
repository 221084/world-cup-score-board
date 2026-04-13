package com.wjaworska.scoreboard;

import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

class GameTest {

    @Test
    void shouldCreateNewGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());

        assertThat(game.getCreatedAt()).isNotNull();
    }

    @Test
    void shouldStartGameWithInitialZeroScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());

        game.start();

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isZero();
        assertThat(game.getStartedAt()).isNotNull();
    }

    @Test
    void shouldUpdateGameWithCorrectScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());
        game.start();

        game.updateScore(0, 1);

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isEqualTo(1);
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreForUnstartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                    game.updateScore(0, 1)
                ).withMessageContaining("Game is not in progress");
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreWithLowerValue() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());
        game.start();
        game.updateScore(0, 1);

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                    game.updateScore(0, 0)
                ).withMessageContaining("Cannot update score as it cannot decrease");
    }

    @Test
    void shouldThrowErrorWhenScoreIsNegative() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());
        game.start();

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                    game.updateScore(-1, 0)
                ).withMessageContaining("Cannot update score to negative value");
    }

    @Test
    void shouldFinishGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());
        game.start();

        game.finish();

        assertThat(game.getFinishedAt()).isNotNull();
    }

    @Test
    void shouldThrowErrorWhenFinishingNotStartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.finish()
                ).withMessageContaining("Game is not in progress");

    }

    @Test
    void shouldCalculateTotalScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());
        game.start();
        game.updateScore(1, 3);

        var totalScore = game.getTotalScore();

        assertThat(totalScore).isEqualTo(4);
    }

    @Test
    void shouldThrowErrorWhenCalculatingScoreForNotStartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.now());

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.getTotalScore()
                ).withMessageContaining("Game has not been started");
    }
}
