package com.example.leaderboard.service;

import com.example.dto.PlayerDTO;
import com.example.leaderboard.model.Player;
import com.example.leaderboard.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository repository;
    private static final Logger logger = LoggerFactory.getLogger(PlayerService.class);

    public Player addPlayer(Player player) {
        logger.info("Adding player: {}", player.getName());
        return repository.save(player);
    }

    public List<PlayerDTO> getLeaderboard() {
        logger.info("Fetching leaderboard");
        return repository.findAllByOrderByScoreDesc()
                .stream()
                .map(player -> new PlayerDTO(player.getId(), player.getName(), player.getScore()))
                .toList();
    }

    public Player updateScore(Long id, int score) {
        Player player = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        logger.info("Updating score for player: {}", player.getName());
        player.setScore(score);
        return repository.save(player);
    }
}