package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity extends BaseEntity{
    @Column(name = "username", unique = true, nullable = false)
    private String username;
    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "mail", nullable = false)
    private String mail;
    @Column(name = "date_registration", nullable = false)
    private LocalDate dateRegistration;
    @OneToOne(mappedBy = "user")
    private ProfilePictureEntity profilePicture;
    @OneToMany(mappedBy = "user")
    private List<KitDeckEntity> kitDeckEntityList;

    @PrePersist
    public void prePersist(){
        dateRegistration = LocalDate.now();
    }
}
