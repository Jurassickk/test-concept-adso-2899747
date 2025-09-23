package com.example.demo.users.controller;

import com.example.demo.shared.AbstractController;
import com.example.demo.shared.IService;
import com.example.demo.users.model.dto.TeamDto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/team")
public class TeamController extends AbstractController<TeamDto, Long> {

    public TeamController(IService<TeamDto, Long> service) {
        super(service);
    }
}
