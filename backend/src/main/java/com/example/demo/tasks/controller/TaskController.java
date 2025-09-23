package com.example.demo.tasks.controller;

import com.example.demo.shared.AbstractController;
import com.example.demo.shared.IService;
import com.example.demo.tasks.model.dto.TaskDto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/task")
public class TaskController extends AbstractController<TaskDto, Long> {
    public TaskController(IService<TaskDto, Long> service) {
        super(service);
    }
}
