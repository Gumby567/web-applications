package com.example.demo.controller;

import com.example.demo.dto.NameRequest;
import com.example.demo.dto.NameResponse;
import com.example.demo.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
public class GameController {

    private final GameService gameService;

    // Spring injects GameService automatically (Dependency Injection)
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // ── Task 1: Name endpoint ─────────────────────────────────────────────────
    // POST http://localhost:8080/name
    // Body: { "firstName": "John", "lastName": "Smith" }
    // Response: { "fullName": "John Smith" }

    @PostMapping("/name")
    public NameResponse buildFullName(@RequestBody NameRequest request) {
        String fullName = request.getFirstName() + " " + request.getLastName();
        return new NameResponse(fullName);
    }

    // ── Task 2: Guessing Game ─────────────────────────────────────────────────

    // GET http://localhost:8080/game
    // Returns a unique game id so multiple games can run at the same time
    @GetMapping("/game")
    public String startGame() {
        return gameService.createGame();
    }

    // GET http://localhost:8080/game/{game_id}/guess/{number}
    // Returns hint or congratulations
    @GetMapping("/game/{gameId}/guess/{number}")
    public String makeGuess(
            @PathVariable String gameId,
            @PathVariable int number) {
        return gameService.guess(gameId, number);
    }
}
