package com.wjaworska.scoreboard;

import java.time.OffsetDateTime;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class Game {

    private final String homeTeam;
    private final String awayTeam;
    private int homeTeamScore;
    private int awayTeamScore;
    private final OffsetDateTime createdAt;
    private OffsetDateTime startedAt;
    private OffsetDateTime finishedAt;

    public Game(String homeTeam, String awayTeam, OffsetDateTime createdAt) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.createdAt = createdAt;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public int getHomeTeamScore() {
        return homeTeamScore;
    }

    public int getAwayTeamScore() {
        return awayTeamScore;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    public OffsetDateTime getFinishedAt() {
        return finishedAt;
    }

    public void start() {
        startedAt = OffsetDateTime.now();
        homeTeamScore = 0;
        awayTeamScore = 0;
    }

    public void updateScore(int newHomeTeamScore, int newAwayTeamScore) {
        validateUpdatedScore(newHomeTeamScore, newAwayTeamScore);
        homeTeamScore = newHomeTeamScore;
        awayTeamScore = newAwayTeamScore;
    }

    public void finish() {
        validateGameIsInProgress();
        finishedAt = OffsetDateTime.now();
    }

    public int getTotalScore() {
        validateGameWasStarted();
        return homeTeamScore + awayTeamScore;
    }

    public boolean isInProgress() {
        return nonNull(startedAt) && isNull(finishedAt);
    }

    private void validateUpdatedScore(int newHomeTeamScore, int newAwayTeamScore) {
        validateGameIsInProgress();
        validateNonNegativeScore(newHomeTeamScore, newAwayTeamScore);
        validateScoreNotDecrease(newHomeTeamScore, newAwayTeamScore);
    }

    private void validateGameWasStarted() {
        if (isNull(startedAt)) {
            throw new IllegalStateException("Game has not been started");
        }
    }

    private void validateGameIsInProgress() {
        if (!isInProgress()) {
            throw new IllegalStateException("Game is not in progress");
        }
    }

    private void validateNonNegativeScore(int newHomeTeamScore, int newAwayTeamScore) {
        if (newHomeTeamScore < 0 || newAwayTeamScore < 0) {
            throw new IllegalArgumentException("Cannot update score to negative value");
        }
    }

    private void validateScoreNotDecrease(int newHomeTeamScore, int newAwayTeamScore) {
        if (newHomeTeamScore < homeTeamScore || newAwayTeamScore < awayTeamScore) {
            throw new IllegalStateException("Cannot update score as it cannot decrease");
        }
    }
}
