package com.example.petcare.service;

import com.example.petcare.dto.PetResponse;
import com.example.petcare.dto.UserResponse;
import com.example.petcare.exception.NotFoundException;
import com.example.petcare.model.UserEntity;
import com.example.petcare.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private  final UserRepository userRepository;

    public UserEntity createUser(UserEntity data){
      return  userRepository.save(data);
    }

    public UserResponse getByUuid(String uuid){
       UserEntity data = userRepository.findByUuidWithPets(uuid).orElseThrow(() -> new NotFoundException("Urser not found"));
        return UserResponse.builder()
                .id(data.getId())
                .uuid(data.getUuid())
                .name(data.getName())
                .pets(data.getPets().stream().map(p -> PetResponse.builder().id(p.getId()).name(p.getName()).build()).toList())
                .build();
    }
}
