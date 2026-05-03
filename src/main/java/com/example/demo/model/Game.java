package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.OffsetDateTime;

@Table("game")
public class Game {

    @Id
    private Long id;

    private String playerName;
    private int secretNumber;
    private int attempts;
    private boolean won;
    private OffsetDateTime createdAt;

    public Game() {
    }

    public Game(String playerName, int secretNumber) {
        this.playerName = playerName;
        this.secretNumber = secretNumber;
        this.attempts = 0;
        this.won = false;
        this.createdAt = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getSecretNumber() { return secretNumber; }
    public void setSecretNumber(int secretNumber) { this.secretNumber = secretNumber; }

    public int getAttempts() { return attempts; }
    public void setAttempts(int attempts) { this.attempts = attempts; }

    public boolean isWon() { return won; }
    public void setWon(boolean won) { this.won = won; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
