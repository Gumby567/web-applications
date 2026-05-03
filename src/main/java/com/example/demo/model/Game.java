package com.example.demo.model;

import java.util.Random;

public class Game {
    private final String id;
    private final int secretNumber;
    private int attempts;

    public Game(String id) {
        this.id = id;
        this.secretNumber = new Random().nextInt(100) + 1; // 1 to 100
        this.attempts = 0;
    }

    public String getId() { return id; }
    public int getSecretNumber() { return secretNumber; }
    public int getAttempts() { return attempts; }

    public void incrementAttempts() { this.attempts++; }
}
