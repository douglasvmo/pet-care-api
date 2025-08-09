package com.example.petcare.repository;

import com.example.petcare.model.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetRepository extends JpaRepository<PetEntity, Long> {

    Optional<PetEntity> findByUuid(String uuid);
}
