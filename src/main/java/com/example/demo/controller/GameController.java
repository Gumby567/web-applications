package com.example.demo.controller;

import com.example.demo.model.Game;
import com.example.demo.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // POST /game/start?playerName=Alice  -> creates a new game
    @PostMapping("/start")
    public ResponseEntity<Game> startGame(@RequestParam String playerName) {
        Game game = gameService.createGame(playerName);
        return ResponseEntity.ok(game);
    }

    // POST /game/{id}/guess?number=42  -> make a guess
    @PostMapping("/{id}/guess")
    public ResponseEntity<String> makeGuess(@PathVariable Long id,
                                            @RequestParam int number) {
        String result = gameService.makeGuess(id, number);
        return ResponseEntity.ok(result);
    }

    // GET /game/{id}  -> get game state
    @GetMapping("/{id}")
    public ResponseEntity<Game> getGame(@PathVariable Long id) {
        Game game = gameService.getGame(id);
        return ResponseEntity.ok(game);
    }

    // GET /game  -> get all games
    @GetMapping
    public ResponseEntity<List<Game>> getAllGames() {
        return ResponseEntity.ok(gameService.getAllGames());
    }

    // GET /game/player?name=Alice  -> get all games for a player
    @GetMapping("/player")
    public ResponseEntity<List<Game>> getGamesByPlayer(@RequestParam String name) {
        return ResponseEntity.ok(gameService.getGamesByPlayer(name));
    }
}
