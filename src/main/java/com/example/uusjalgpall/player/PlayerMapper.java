package com.example.uusjalgpall.player;

import com.example.uusjalgpall.player.dto.PlayerRecordResponseDTO;
import com.example.uusjalgpall.player.dto.PlayerRequestDTO;
import com.example.uusjalgpall.player.dto.PlayerResponseDTO;
import com.example.uusjalgpall.playerRecord.PlayerRecord;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlayerMapper {

    // PlayerMapper.java -> toRecordResponse meetod:
    public PlayerRecordResponseDTO toRecordResponse(PlayerRecord record) {
        if (record == null) return null;

        return new PlayerRecordResponseDTO(
                record.getId(),
                record.getRecordDate(),
                record.getMinutesPlayed(),
                record.getGoals(),
                record.getAssists(),
                record.getTotalPoints(),
                record.getSpeed10m(),
                record.getSpeed30m(),
                record.getMasTest()
        );
    }


    public PlayerResponseDTO toResponse(Player player) {
        if (player == null) return null;

        List<PlayerRecordResponseDTO> recordDtos = player.getRecords() == null
                ? List.of()
                : player.getRecords().stream()
                .map(this::toRecordResponse)
                .toList();

        return new PlayerResponseDTO(
                player.getId(),
                player.getName(),
                player.getNationality(),
                player.getClub(),
                player.getBirthdate(),
                player.getAge(),
                player.getHeight(),
                player.getPosition(),
                player.getPreferredFoot(),
                player.getImageUrl(),
                player.getUpdatedAt(),
                toRecordResponse(player.getLatestRecord()),
                recordDtos
        );
    }

    public Player toEntity(PlayerRequestDTO dto) {
        if (dto == null) return null;

        Player player = new Player();
        updateEntityFromDto(player, dto);
        return player;
    }

    public void updateEntityFromDto(Player existing, PlayerRequestDTO dto) {
        existing.setName(dto.name());
        existing.setNationality(dto.nationality());
        existing.setClub(dto.club());
        existing.setBirthdate(dto.birthdate());
        existing.setHeight(dto.height());
        existing.setPosition(dto.position());
        existing.setPreferredFoot(dto.preferredFoot());
        if (dto.imageUrl() != null && !dto.imageUrl().isBlank()) {
            existing.setImageUrl(dto.imageUrl());
        }
    }
}
