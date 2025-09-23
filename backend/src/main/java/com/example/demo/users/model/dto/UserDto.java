package com.example.demo.users.model.dto;

import com.example.demo.shared.BaseDto;
import lombok.Data;

@Data
public class UserDto extends BaseDto {

    private String name;
    private String email;
    private String password;
}
