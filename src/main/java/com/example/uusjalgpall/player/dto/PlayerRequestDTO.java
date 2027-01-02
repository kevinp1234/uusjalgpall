package com.example.uusjalgpall.player.dto;

import java.time.LocalDate;

public record PlayerRequestDTO(
        String name,
        String nationality,
        String club,
        LocalDate birthdate,
        Integer height,
        String position,
        String preferredFoot,
        String imageUrl
) {}
