package com.example.publishsystem;

import java.time.LocalDate;
import java.util.Date;

public  record Publication(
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
