package com.example.petcare.dto;

import lombok.Builder;

import java.util.List;


@Builder
public record UserResponse(Long id, String uuid, String name, List<PetResponse> pets) {}
