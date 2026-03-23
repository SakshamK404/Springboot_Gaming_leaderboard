package com.example.leaderboard.controller;

import com.example.dto.PlayerDTO;
import com.example.leaderboard.model.Player;
import com.example.leaderboard.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService service;

    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        return service.addPlayer(player);
    }

    @GetMapping("/leaderboard")
    public List<PlayerDTO> getLeaderboard() {
        return service.getLeaderboard();
    }

    @PutMapping("/{id}/score")
    public Player updateScore(@PathVariable Long id, @RequestParam int score) {
        return service.updateScore(id, score);
    }
}