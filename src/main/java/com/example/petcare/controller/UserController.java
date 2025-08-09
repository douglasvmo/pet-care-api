package com.example.petcare.controller;

import com.example.petcare.dto.PetResponse;
import com.example.petcare.dto.UserCreateRequest;
import com.example.petcare.dto.UserResponse;
import com.example.petcare.model.PetEntity;
import com.example.petcare.model.UserEntity;
import com.example.petcare.service.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserEntity create(@RequestBody UserCreateRequest data){
        UserEntity user = new UserEntity();
        user.setUuid(data.getId());
        user.setName(data.getName());

        return userService.createUser(user);
    }

    @GetMapping("/{uuid}")
    public UserResponse getAllPetsByUser(@PathVariable String uuid) {
        return userService.getByUuid(uuid);
    }
}
