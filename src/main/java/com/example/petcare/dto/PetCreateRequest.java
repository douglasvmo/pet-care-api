package com.example.petcare.dto;

import lombok.Data;

@Data
public class PetCreateRequest {
    private String id;
    private String name;
    private Integer brith;
}
