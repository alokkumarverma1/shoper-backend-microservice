package com.shoper.user_service.dto;

import lombok.Data;
import lombok.Getter;

@Data
public class UserDto {

    private String name;
    private String email;
    private String number;
    private String password;
    private String city;
    private String gender;

}