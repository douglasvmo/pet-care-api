package com.example.petcare.service;

import com.example.petcare.dto.PetCreateRequest;
import com.example.petcare.model.PetEntity;
import com.example.petcare.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PetService {
    private final  PetRepository petRepository;

    public PetService(PetRepository petRepository){
        this.petRepository = petRepository;
    }

    public Optional<PetEntity> getById(String uuid) {
        return petRepository.findByUuid(uuid);
    }

    public PetEntity create(PetEntity data){
        return petRepository.save(data);
    }
}
