package com.example.quicklet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profile_picture")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfilePictureEntity extends BaseEntity{
    @Column(name = "file_name", nullable = false)
    private String fileName;
    @OneToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
