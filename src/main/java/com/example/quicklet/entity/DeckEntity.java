package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "decks")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeckEntity extends BaseEntity{
    @Column(name = "deck_name", nullable = false)
    private String deckName;
    @Column(name = "date_created", nullable = false, columnDefinition = "date default now()")
    private LocalDate dateCreated;
    @ManyToOne(fetch =   FetchType.LAZY)
    @JoinColumn(name = "kit_id")
    private KitDeckEntity kitDeck;
    @OneToMany(mappedBy = "deckEntity")
    private List<FlashCardEntity> flashCardEntities;
}
