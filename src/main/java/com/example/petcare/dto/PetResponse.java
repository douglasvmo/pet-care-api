package com.example.petcare.dto;

import lombok.Builder;

@Builder
public record PetResponse(Long id, String uuid, String name) {
}
