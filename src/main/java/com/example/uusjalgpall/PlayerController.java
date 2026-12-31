package com.example.uusjalgpall;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")
public class PlayerController {

    private final PlayerService service;

    public PlayerController(PlayerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Player> getAllPlayers() {
        return service.getAllPlayers();
    }

    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        return service.addPlayer(player);
    }

    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player updatedPlayer) {
        return service.updatePlayer(id, updatedPlayer);
    }

    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) {
        service.deletePlayer(id);
    }

    @PostMapping("/{id}/records")
    public PlayerRecord addRecord(@PathVariable Long id, @RequestBody PlayerRecord record) {
        return service.addRecord(id, record);
    }

    @DeleteMapping("/records/{recordId}")
    public void deleteRecord(@PathVariable Long recordId) {
        service.deleteRecord(recordId);
    }
}
