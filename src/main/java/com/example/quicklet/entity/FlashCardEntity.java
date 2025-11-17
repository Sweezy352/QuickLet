package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "flash_cards")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCardEntity extends BaseEntity{
    @Column(name = "word", nullable = false)
    private String word;
    @Column(name = "word_translation")
    private String wordTranslation;
    @Column(name = "date_created", nullable = false, columnDefinition = "date default now()")
    private LocalDate dateCreated;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "deck_id")
    private DeckEntity deckEntity;
    @OneToMany(mappedBy = "flashCard")
    private List<PictureCardEntity> pictureCardEntities;
}
