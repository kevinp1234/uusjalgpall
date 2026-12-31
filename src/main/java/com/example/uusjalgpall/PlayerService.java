package com.example.uusjalgpall;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerRecordRepository recordRepository;

    public PlayerService(PlayerRepository playerRepository, PlayerRecordRepository recordRepository) {
        this.playerRepository = playerRepository;
        this.recordRepository = recordRepository;
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public Player addPlayer(Player player) {
        return playerRepository.save(player);
    }

    public Player updatePlayer(Long id, Player updatedPlayer) {
        Player existing = playerRepository.findById(id).orElseThrow();
        existing.setName(updatedPlayer.getName());
        existing.setNationality(updatedPlayer.getNationality());
        existing.setClub(updatedPlayer.getClub());
        existing.setBirthdate(updatedPlayer.getBirthdate());
        existing.setHeight(updatedPlayer.getHeight());
        existing.setPosition(updatedPlayer.getPosition());
        existing.setPreferredFoot(updatedPlayer.getPreferredFoot());
        return playerRepository.save(existing);
    }

    public void deletePlayer(Long id) {
        playerRepository.deleteById(id);
    }

    public PlayerRecord addRecord(Long playerId, PlayerRecord record) {
        Player player = playerRepository.findById(playerId).orElseThrow();
        record.setPlayer(player);
        if (record.getRecordDate() == null) record.setRecordDate(LocalDate.now());
        if (record.getGoals() == null || record.getGoals() < 0) record.setGoals(0);
        if (record.getAssists() == null || record.getAssists() < 0) record.setAssists(0);
        return recordRepository.save(record);
    }

    public void deleteRecord(Long recordId) {
        recordRepository.deleteById(recordId);
    }
}
