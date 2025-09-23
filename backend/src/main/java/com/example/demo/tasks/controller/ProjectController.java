package com.example.demo.tasks.controller;

import com.example.demo.shared.AbstractController;
import com.example.demo.shared.IService;
import com.example.demo.tasks.model.dto.ProjectDto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/project")
public class ProjectController extends AbstractController<ProjectDto, Long> {
    public ProjectController(IService<ProjectDto, Long> service) {
        super(service);
    }
}
