package com.example.uusjalgpall;

import org.springframework.web.bind.annotation.*;
import java.text.Collator;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")
public class PlayerController {

    private final PlayerRepository repository;

    public PlayerController(PlayerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Player> getAllPlayers() {
        List<Player> players = repository.findAll();
        Collator estonianCollator = Collator.getInstance(new Locale("et", "EE"));

        players.sort((a, b) -> {
            String lastA = a.getName().trim().substring(a.getName().trim().lastIndexOf(" ") + 1);
            String lastB = b.getName().trim().substring(b.getName().trim().lastIndexOf(" ") + 1);
            return estonianCollator.compare(lastA, lastB);
        });

        return players;
    }

    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        return repository.save(player);
    }

    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player updatedPlayer) {
        updatedPlayer.setId(id);
        return repository.save(updatedPlayer);
    }

    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
