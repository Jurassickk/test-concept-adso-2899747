package com.example.demo.users.controller;

import com.example.demo.shared.AbstractController;
import com.example.demo.shared.IService;
import com.example.demo.users.model.dto.UserDto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController extends AbstractController<UserDto, Long> {

    public UserController(IService<UserDto, Long> service) {
        super(service);
    }
}
