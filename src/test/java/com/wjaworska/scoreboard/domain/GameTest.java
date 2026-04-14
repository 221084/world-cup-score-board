package com.wjaworska.scoreboard.domain;

import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

class GameTest {

    @Test
    void shouldCreateNewGame() {
        var createTime = OffsetDateTime.parse("2026-01-10T10:00:00Z");
        var game = new Game("Mexico", "Canada", createTime);

        assertThat(game.getCreatedAt()).isEqualTo(createTime);
    }

    @Test
    void shouldStartGameWithInitialZeroScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));

        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isZero();
    }

    @Test
    void shouldThrowErrorWhenStartedBeforeCreated() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.start(OffsetDateTime.parse("2026-01-10T09:10:00Z"))
                ).withMessageContaining("Timeline violation. Expected createdAt ≤ startedAt ≤ finishedAt.");
    }

    @Test
    void shouldUpdateGameWithCorrectScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T10:10:00Z"));

        game.updateScore(0, 1);

        assertThat(game.getHomeTeamScore()).isZero();
        assertThat(game.getAwayTeamScore()).isEqualTo(1);
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreForUnstartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                    game.updateScore(0, 1)
                ).withMessageContaining("Game is not in progress");
    }

    @Test
    void shouldThrowErrorWhenUpdateScoreWithLowerValue() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));
        game.updateScore(0, 1);

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                    game.updateScore(0, 0)
                ).withMessageContaining("Cannot update score as it cannot decrease");
    }

    @Test
    void shouldThrowErrorWhenScoreIsNegative() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() ->
                    game.updateScore(-1, 0)
                ).withMessageContaining("Cannot update score to negative value");
    }

    @Test
    void shouldFinishGame() {
        var finishTime = OffsetDateTime.parse("2026-01-10T12:30:00Z");
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));

        game.finish(finishTime);

        assertThat(game.getFinishedAt()).isEqualTo(finishTime);
    }

    @Test
    void shouldThrowErrorWhenFinishGameBeforeStarted() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-10T11:00:00Z"));

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.finish(OffsetDateTime.parse("2026-01-10T10:30:00Z"))
                ).withMessageContaining("Timeline violation. Expected createdAt ≤ startedAt ≤ finishedAt.");
    }

    @Test
    void shouldThrowErrorWhenFinishingNotStartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.finish(OffsetDateTime.parse("2026-01-10T12:30:00Z"))
                ).withMessageContaining("Game is not in progress");

    }

    @Test
    void shouldCalculateTotalScore() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));
        game.start(OffsetDateTime.parse("2026-01-11T10:00:00Z"));
        game.updateScore(1, 3);

        var totalScore = game.getTotalScore();

        assertThat(totalScore).isEqualTo(4);
    }

    @Test
    void shouldThrowErrorWhenCalculatingScoreForNotStartedGame() {
        var game = new Game("Mexico", "Canada", OffsetDateTime.parse("2026-01-10T10:00:00Z"));

        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() ->
                        game.getTotalScore()
                ).withMessageContaining("Game has not been started");
    }
}
