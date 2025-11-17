package com.example.quicklet.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeckDtoResponse {
    private Long id;
    private String deckName;
    private LocalDate dateCreated;
}
