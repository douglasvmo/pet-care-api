package com.example.petcare.dto;

import lombok.Data;

@Data
public class ErrorResponse {
   private boolean success;
   private String message;

    public ErrorResponse(String message) {
        this.success = false;
        this.message = message;
    }
}
