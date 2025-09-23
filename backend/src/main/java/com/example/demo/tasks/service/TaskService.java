package com.example.demo.tasks.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.tasks.model.entity.Task;
import com.example.demo.tasks.model.dto.TaskDto;
import com.example.demo.shared.IRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService extends AbstractService<Task, TaskDto, Long> {
    public TaskService(IRepository<Task, Long> repository) {
        super(repository);
    }

    @Override
    protected Task toEntity(TaskDto dto) {
        Task entity = new Task();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        // Mapea otros campos relevantes
        return entity;
    }

    @Override
    protected TaskDto toDto(Task entity) {
        TaskDto dto = new TaskDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        // Mapea otros campos relevantes
        return dto;
    }
}
