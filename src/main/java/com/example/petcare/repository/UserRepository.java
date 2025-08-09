package com.example.petcare.repository;

import com.example.petcare.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Query("SELECT u FROM UserEntity u LEFT JOIN FETCH u.pets WHERE u.uuid = :uuid")
    Optional<UserEntity> findByUuidWithPets(String uuid);
}
