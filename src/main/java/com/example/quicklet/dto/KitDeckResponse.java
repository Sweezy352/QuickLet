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
public class KitDeckResponse {
    private Long id;
    private String kitName;
    private Boolean isPublic;
    private LocalDate dateCreated;
    private UserDtoView user;
}
