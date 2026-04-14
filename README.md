# Football World Cup Score Board

## Overview
A simple in-memory library for a new Live Football World Cup Score Board that shows matches and scores.
The solution follows a Test-Driven Development (TDD) approach.

## Features
- Start a game (initial score is 0–0)
- Finish a game (remove from scoreboard)
- Update score for ongoing games
- Get summary of games ordered by total score

## Tech Stack
- Java 17+
- JUnit 5
- Maven

## How to run
Clone repository
`git clone https://github.com/221084/world-cup-score-board.git`

Run tests
`mvn test`

Build and install library jar
`mvn install`

## Assumptions & Design Decisions
- Games are assumed to already exist in the system - duplicate validation and team name validation are omitted
- A game is uniquely identified by the pair (homeTeam, awayTeam)
- The model is simplified and does not support multiple matches between the same pair of teams
- The solution uses an in-memory store (no persistence layer)
- Concurrency is not considered (single-threaded use case)
- Sorting logic is implemented inline to keep the solution simple and avoid unnecessary abstraction
- A repository interface is introduced to allow future extensibility (e.g. database-backed implementation)
- Logging was intentionally omitted as the library has no external interactions and does not require runtime observability 