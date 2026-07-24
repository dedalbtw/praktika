package com.example.publishsystem.records;

import com.example.publishsystem.enums.PublicationStatus;

import java.time.LocalDate;

public record Publication(
        Long ID,
        Long userID,
        LocalDate creationDate,
        String category,
        String name,
        String description,
        Long price,
        PublicationStatus status
) {
}
