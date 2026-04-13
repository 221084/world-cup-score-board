package com.wjaworska.scoreboard;

import java.time.OffsetDateTime;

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
}
