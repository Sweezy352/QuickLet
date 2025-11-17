package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "picture_for_card")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PictureCardEntity extends BaseEntity{
    @Column(name = "file_name", nullable = false)
    private String fileName;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flash_card_id")
    private FlashCardEntity flashCard;
}
