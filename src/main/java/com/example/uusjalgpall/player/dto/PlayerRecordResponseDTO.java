// PlayerRecordResponseDTO.java
package com.example.uusjalgpall.player.dto;

import java.time.LocalDate;

public record PlayerRecordResponseDTO(
        Long id,
        LocalDate recordDate,
        Integer minutesPlayed,
        Integer goals,
        Integer assists,
        Integer totalPoints,
        Double speed10m,
        Double speed30m,
        Double masTest
) {}
