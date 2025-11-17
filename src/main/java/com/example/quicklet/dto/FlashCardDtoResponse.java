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
public class FlashCardDtoResponse {
    private Long id;
    private String word;
    private String wordTranslation;
    private LocalDate dateCreated;
    private PictureResponse pictureResponse;
}
