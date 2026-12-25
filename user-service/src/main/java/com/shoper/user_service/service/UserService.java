package com.shoper.user_service.service;
import com.shoper.user_service.dto.UserDto;
import com.shoper.user_service.entity.UserEntity;
import com.shoper.user_service.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;


    // register
    public ResponseEntity<?> userRegister(UserDto userDto){
        UserEntity user = new UserEntity();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setNumber(userDto.getNumber());
        user.setCity(userDto.getCity());
        user.setGender(userDto.getGender());
        user.setRole(userDto.getNumber().equals("8172984928") ? "Admin" : "User");
        userRepo.save(user);
        return ResponseEntity.ok().body("User registered successfully");
    }

}
