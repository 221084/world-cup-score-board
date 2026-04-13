package com.wjaworska.scoreboard;

import java.time.OffsetDateTime;

import static java.util.Objects.isNull;

public class Game {

    private final String homeTeam;
    private final String awayTeam;
    private int homeTeamScore;
    private int awayTeamScore;
    private OffsetDateTime startedAt;

    public Game(String homeTeam, String awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
    }

    public int getHomeTeamScore() {
        return homeTeamScore;
    }

    public int getAwayTeamScore() {
        return awayTeamScore;
    }

    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    public void start() {
        startedAt = OffsetDateTime.now();
        homeTeamScore = 0;
        awayTeamScore = 0;
    }

    public void updateScore(int newHomeTeamScore, int newAwayTeamScore) {
        if (isNull(startedAt)) {
            throw new IllegalStateException("Cannot update score of a game which has not been started");
        }
        if (newHomeTeamScore < 0 || newAwayTeamScore < 0) {
            throw new IllegalArgumentException("Cannot update score to negative value");
        }
        if (newHomeTeamScore < homeTeamScore || newAwayTeamScore < awayTeamScore) {
            throw new IllegalStateException("Cannot update score as it cannot decrease");
        }
        homeTeamScore = newHomeTeamScore;
        awayTeamScore = newAwayTeamScore;
    }
}
