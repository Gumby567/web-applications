package com.example.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {

    private GameService gameService;

    @BeforeEach
    void setUp() {
        gameService = new GameService();
    }

    @Test
    void createGame_returnsNonNullId() {
        String id = gameService.createGame();
        assertNotNull(id);
        assertFalse(id.isBlank());
    }

    @Test
    void createGame_eachCallReturnsUniqueId() {
        String id1 = gameService.createGame();
        String id2 = gameService.createGame();
        assertNotEquals(id1, id2);
    }

    @Test
    void guess_unknownGameId_returnsNotFoundMessage() {
        String result = gameService.guess("nonexistent-id", 50);
        assertTrue(result.contains("not found"));
    }

    @Test
    void guess_correctAnswer_returnsCorrectMessage() {
        // We can't know the secret number directly, so we brute-force 1-100
        String gameId = gameService.createGame();
        String result = null;
        for (int i = 1; i <= 100; i++) {
            result = gameService.guess(gameId, i);
            if (result.startsWith("Correct")) break;
        }
        assertNotNull(result);
        assertTrue(result.startsWith("Correct, it took you"));
        assertTrue(result.contains("times"));
    }

    @Test
    void guess_hintMessages_areCorrect() {
        // Play a game; all non-correct responses must be one of the two hints
        String gameId = gameService.createGame();
        String lastResult = null;
        for (int i = 1; i <= 100; i++) {
            lastResult = gameService.guess(gameId, i);
            if (lastResult.startsWith("Correct")) break;
            assertTrue(
                lastResult.equals("Nr is bigger") || lastResult.equals("Nr is smaller"),
                "Unexpected hint: " + lastResult
            );
        }
    }

    @Test
    void guess_afterCorrect_gameIsRemoved() {
        String gameId = gameService.createGame();
        // Guess until correct
        for (int i = 1; i <= 100; i++) {
            String r = gameService.guess(gameId, i);
            if (r.startsWith("Correct")) break;
        }
        // Now the game should be gone
        String afterResult = gameService.guess(gameId, 50);
        assertTrue(afterResult.contains("not found"));
    }
}
