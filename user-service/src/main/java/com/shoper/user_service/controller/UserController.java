package com.shoper.user_service.controller;

import com.shoper.user_service.dto.UserDto;
import com.shoper.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    public UserService userService;


    // user register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDto userDto){
        ResponseEntity<?> res = userService.userRegister(userDto);
        return res;
    };

    // user login
    @PostMapping("/login")
    public String login(){
        return "good";
    };



    // user update acount

    // user delete acount

}
