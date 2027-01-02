package com.example.uusjalgpall.player.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record PlayerResponseDTO(
        Long id,
        String name,
        String nationality,
        String club,
        LocalDate birthdate,
        int age,
        Integer height,
        String position,
        String preferredFoot,
        String imageUrl,
        LocalDateTime updatedAt,
        PlayerRecordResponseDTO latestRecord,
        List<PlayerRecordResponseDTO> records
) {}
