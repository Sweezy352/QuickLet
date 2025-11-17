package com.example.quicklet.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoView {
    private Long id;
    private String username;
    private PictureResponse profilePicture;
}
