package com.example.uusjalgpall.player;

import com.example.uusjalgpall.player.dto.PlayerRecordResponseDTO;
import com.example.uusjalgpall.player.dto.PlayerRequestDTO;
import com.example.uusjalgpall.player.dto.PlayerResponseDTO;
import com.example.uusjalgpall.playerRecord.PlayerRecord;
import com.example.uusjalgpall.playerRecord.PlayerRecordRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerRecordRepository recordRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository,
                         PlayerRecordRepository recordRepository,
                         PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.recordRepository = recordRepository;
        this.playerMapper = playerMapper;
    }

    public List<PlayerResponseDTO> getAllPlayers() {
        return playerRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(playerMapper::toResponse)
                .toList();
    }

    public PlayerResponseDTO getPlayerById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mängijat ID-ga " + id + " ei leitud"));
        return playerMapper.toResponse(player);
    }

    public PlayerResponseDTO addPlayer(PlayerRequestDTO dto) {
        Player player = playerMapper.toEntity(dto);
        return playerMapper.toResponse(playerRepository.save(player));
    }

    public PlayerResponseDTO updatePlayer(Long id, PlayerRequestDTO dto) {
        Player existing = playerRepository.findById(id).orElseThrow();
        playerMapper.updateEntityFromDto(existing, dto);
        existing.setUpdatedAt(LocalDateTime.now());
        return playerMapper.toResponse(playerRepository.save(existing));
    }

    // Salvestab mängija uue profiilipildi serverisse ja kustutab eelmise pildi eest ära
    public PlayerResponseDTO savePlayerPhoto(Long id, MultipartFile file) throws IOException {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mängijat ID-ga " + id + " ei leitud"));

        // Kustuta eelmine pildifail kettalt, et 'uploads' kausta ei jääks vanu faile
        deletePhysicalPhotoIfExists(player.getImageUrl());

        // Kontrolli, kas 'uploads' kaust on olemas; kui mitte, loo see
        Path uploadDir = Paths.get("uploads");
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        // Võta faili laiend (nt .jpg või .png) ja genereeri unikaalne failinimi
        String originalFilename = file.getOriginalFilename();
        String extension = (originalFilename != null && originalFilename.contains("."))
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : ".jpg";

        String filename = "player_" + id + "_" + System.currentTimeMillis() + extension;

        // Kopeeri üleslaetud pilt serveri kausta
        Files.copy(file.getInputStream(), uploadDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);

        // Salvesta uue pildi veebiaadress ja uuendamise aeg andmebaasi
        player.setImageUrl("http://localhost:8080/uploads/" + filename);
        player.setUpdatedAt(LocalDateTime.now());
        return playerMapper.toResponse(playerRepository.save(player));
    }

    // Eemaldab mängija profiilipildi nii kettalt kui ka andmebaasist
    public PlayerResponseDTO deletePlayerPhoto(Long id) throws IOException {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mängijat ID-ga " + id + " ei leitud"));

        // Kustuta pildifail 'uploads' kaustast
        deletePhysicalPhotoIfExists(player.getImageUrl());

        // Tühjenda pildi viide andmebaasis ja uuenda muutmise aega
        player.setImageUrl(null);
        player.setUpdatedAt(LocalDateTime.now());
        return playerMapper.toResponse(playerRepository.save(player));
    }

    // Kustutab mängija koos tema profiilipildi ja statistikakirjetega
    public void deletePlayer(Long id) throws IOException {
        Player player = playerRepository.findById(id).orElse(null);
        if (player != null) {
            // Kustuta mängija pildifail kettalt enne kirje eemaldamist
            deletePhysicalPhotoIfExists(player.getImageUrl());
            playerRepository.delete(player);
        }
    }

    public PlayerRecordResponseDTO addRecord(Long id, PlayerRecord record) {
        Player player = playerRepository.findById(id).orElseThrow();
        record.setPlayer(player);
        if (record.getRecordDate() == null) record.setRecordDate(LocalDate.now());
        if (record.getGoals() == null || record.getGoals() < 0) record.setGoals(0);
        if (record.getAssists() == null || record.getAssists() < 0) record.setAssists(0);
        return playerMapper.toRecordResponse(recordRepository.save(record));
    }

    public void deleteRecord(Long recordId) {
        recordRepository.deleteById(recordId);
    }

    // Abimeetod: leiab URL-i lõpust failinime ja kustutab faili 'uploads' kaustast, kui see on olemas
    private void deletePhysicalPhotoIfExists(String imageUrl) throws IOException {
        if (imageUrl != null && !imageUrl.isBlank()) {
            String filename = imageUrl.substring(imageUrl.lastIndexOf("/") + 1);
            Path filePath = Paths.get("uploads").resolve(filename);
            Files.deleteIfExists(filePath);
        }
    }
}
