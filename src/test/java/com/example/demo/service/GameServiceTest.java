package com.example.demo.service;

import com.example.demo.model.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class GameServiceTest {

    @Autowired
    private GameService gameService;

    @Test
    void createGame_savesGameToDatabase() {
        Game game = gameService.createGame("Alice");

        assertNotNull(game.getId());
        assertEquals("Alice", game.getPlayerName());
        assertFalse(game.isWon());
        assertEquals(0, game.getAttempts());
        assertTrue(game.getSecretNumber() >= 1 && game.getSecretNumber() <= 100);
    }

    @Test
    void makeGuess_tooLow_returnsTooLow() {
        Game game = gameService.createGame("Bob");
        // Force a high secret number that we can reliably guess below
        // We test the logic by checking the secret number directly
        String result;
        if (game.getSecretNumber() > 1) {
            result = gameService.makeGuess(game.getId(), 1);
            // 1 is always too low unless secret is 1
            if (game.getSecretNumber() == 1) {
                assertEquals("CORRECT", result);
            } else {
                assertEquals("TOO_LOW", result);
            }
        }
    }

    @Test
    void makeGuess_tooHigh_returnsTooHigh() {
        Game game = gameService.createGame("Carol");
        String result;
        if (game.getSecretNumber() < 100) {
            result = gameService.makeGuess(game.getId(), 100);
            if (game.getSecretNumber() == 100) {
                assertEquals("CORRECT", result);
            } else {
                assertEquals("TOO_HIGH", result);
            }
        }
    }

    @Test
    void makeGuess_correct_setsWonAndIncrementsAttempts() {
        Game game = gameService.createGame("Dave");
        String result = gameService.makeGuess(game.getId(), game.getSecretNumber());

        assertEquals("CORRECT", result);

        Game updated = gameService.getGame(game.getId());
        assertTrue(updated.isWon());
        assertEquals(1, updated.getAttempts());
    }

    @Test
    void makeGuess_afterWon_returnsAlreadyWon() {
        Game game = gameService.createGame("Eve");
        gameService.makeGuess(game.getId(), game.getSecretNumber());

        String secondGuess = gameService.makeGuess(game.getId(), game.getSecretNumber());
        assertEquals("GAME_ALREADY_WON", secondGuess);
    }

    @Test
    void getAllGames_returnsGames() {
        gameService.createGame("Frank");
        List<Game> games = gameService.getAllGames();
        assertFalse(games.isEmpty());
    }

    @Test
    void getGamesByPlayer_returnsOnlyThatPlayersGames() {
        gameService.createGame("Grace");
        List<Game> graceGames = gameService.getGamesByPlayer("Grace");
        assertTrue(graceGames.stream().allMatch(g -> g.getPlayerName().equals("Grace")));
    }
}
