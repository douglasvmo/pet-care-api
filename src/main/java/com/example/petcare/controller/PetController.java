package com.example.petcare.controller;

import com.example.petcare.dto.PetCreateRequest;
import com.example.petcare.model.PetEntity;
import com.example.petcare.service.PetService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/pets")
@AllArgsConstructor()
public class PetController {
    private final PetService petService;

    @GetMapping("/{uuid}")
    public PetEntity getById(@PathVariable String uuid){
        return petService.getById(uuid).orElseThrow(()-> new RuntimeException("Not Fond"));
    }

    @PostMapping
    public PetEntity createPet(@RequestBody PetCreateRequest body) {
        PetEntity pet = new PetEntity();
        pet.setUuid(body.getId());
        pet.setName(body.getName());
        pet.setBirth(body.getBrith());

        return petService.create(pet);
    }
}
