package com.example.demo.service;

import com.example.demo.model.Game;
import com.example.demo.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final Random random = new Random();

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    /**
     * Creates a new game for the given player.
     * Picks a random secret number 1–100 and saves it to the database.
     */
    public Game createGame(String playerName) {
        int secretNumber = random.nextInt(100) + 1;
        Game game = new Game(playerName, secretNumber);
        return gameRepository.save(game);
    }

    /**
     * Processes a guess for the given game id.
     * Returns "TOO_LOW", "TOO_HIGH", or "CORRECT".
     */
    public String makeGuess(Long gameId, int guess) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found: " + gameId));

        if (game.isWon()) {
            return "GAME_ALREADY_WON";
        }

        game.setAttempts(game.getAttempts() + 1);

        String result;
        if (guess < game.getSecretNumber()) {
            result = "TOO_LOW";
        } else if (guess > game.getSecretNumber()) {
            result = "TOO_HIGH";
        } else {
            game.setWon(true);
            result = "CORRECT";
        }

        gameRepository.save(game);
        return result;
    }

    /**
     * Returns all games stored in the database.
     */
    public List<Game> getAllGames() {
        return (List<Game>) gameRepository.findAll();
    }

    /**
     * Returns all games for a specific player.
     */
    public List<Game> getGamesByPlayer(String playerName) {
        return gameRepository.findByPlayerName(playerName);
    }

    /**
     * Returns a game by id.
     */
    public Game getGame(Long gameId) {
        return gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found: " + gameId));
    }
}
