package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "kit_decks")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KitDeckEntity extends BaseEntity{
    @Column(name = "kit_name", nullable = false)
    private String kitName;
    @Column(name = "is_public", nullable = false, columnDefinition = "boolean default true")
    private Boolean isPublic;
    @Column(name = "date_created", nullable = false, columnDefinition = "date default now()")
    private LocalDate dateCreated;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;
    @OneToMany(mappedBy = "kitDeck")
    private List<DeckEntity> deckEntityList;
}
