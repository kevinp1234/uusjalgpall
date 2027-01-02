package com.example.uusjalgpall.player;

import com.example.uusjalgpall.player.dto.PlayerRecordResponseDTO;
import com.example.uusjalgpall.player.dto.PlayerRequestDTO;
import com.example.uusjalgpall.player.dto.PlayerResponseDTO;
import com.example.uusjalgpall.playerRecord.PlayerRecord;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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
    public List<PlayerResponseDTO> getAllPlayers() {
        return service.getAllPlayers();
    }

    @GetMapping("/{id}")
    public PlayerResponseDTO getPlayerById(@PathVariable Long id) {
        return service.getPlayerById(id);
    }

    @PostMapping
    public PlayerResponseDTO addPlayer(@RequestBody PlayerRequestDTO playerDto) {
        return service.addPlayer(playerDto);
    }

    @PutMapping("/{id}")
    public PlayerResponseDTO updatePlayer(@PathVariable Long id, @RequestBody PlayerRequestDTO updatedPlayerDto) {
        return service.updatePlayer(id, updatedPlayerDto);
    }

    @PostMapping("/{id}/photo")
    public PlayerResponseDTO uploadPlayerPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {
        return service.savePlayerPhoto(id, file);
    }

    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) throws IOException {
        service.deletePlayer(id);
    }


    @PostMapping("/{id}/records")
    public PlayerRecordResponseDTO addRecord(@PathVariable Long id, @RequestBody PlayerRecord record) {
        return service.addRecord(id, record);
    }

    @DeleteMapping("/records/{recordId}")
    public void deleteRecord(@PathVariable Long recordId) {
        service.deleteRecord(recordId);
    }

    @DeleteMapping("/{id}/photo")
    public PlayerResponseDTO deletePlayerPhoto(@PathVariable Long id) throws IOException {
        return service.deletePlayerPhoto(id);
    }

}
