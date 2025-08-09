package com.example.petcare.model;

import jakarta.persistence.*;
import lombok.*;


@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pets")
public class PetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private  String uuid;

    @Column(nullable = false)
    private String name;

    private String specie;

    private String race;

    private Integer birth;

    @Lob
    @Column(columnDefinition = "bytea")
    private byte[] photo;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    private UserEntity user;
}
