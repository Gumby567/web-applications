package com.example.demo.service;

import com.example.demo.model.Game;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    // Stores all active games in memory, keyed by game id
    private final Map<String, Game> games = new ConcurrentHashMap<>();

    /**
     * Creates a new game, stores it, and returns its unique id.
     */
    public String createGame() {
        String gameId = UUID.randomUUID().toString();
        games.put(gameId, new Game(gameId));
        return gameId;
    }

    /**
     * Processes a guess for the given game.
     * Returns a hint string or a congratulations message.
     */
    public String guess(String gameId, int number) {
        Game game = games.get(gameId);

        if (game == null) {
            return "Game not found. Please start a new game at /game";
        }

        game.incrementAttempts();

        if (number < game.getSecretNumber()) {
            return "Nr is bigger";
        } else if (number > game.getSecretNumber()) {
            return "Nr is smaller";
        } else {
            // Correct guess - remove the game from memory
            games.remove(gameId);
            return "Correct, it took you " + game.getAttempts() + " times";
        }
    }
}
