package com.example.demo.notifications.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.shared.IRepository;
import com.example.demo.notifications.model.entity.TaskHistory;
import com.example.demo.notifications.model.dto.TaskHistoryDto;
import org.springframework.stereotype.Service;

@Service
public class TaskHistoryService extends AbstractService<TaskHistory, TaskHistoryDto, Long> {
    public TaskHistoryService(IRepository<TaskHistory, Long> repository) {
        super(repository);
    }

    @Override
    protected TaskHistory toEntity(TaskHistoryDto dto) {
        TaskHistory entity = new TaskHistory();
        entity.setId(dto.getId());
        entity.setAction(dto.getAction());
        entity.setDate(dto.getDate());
        entity.setTaskId(dto.getTaskId());
        entity.setUserId(dto.getUserId());
        return entity;
    }

    @Override
    protected TaskHistoryDto toDto(TaskHistory entity) {
        TaskHistoryDto dto = new TaskHistoryDto();
        dto.setId(entity.getId());
        dto.setAction(entity.getAction());
        dto.setDate(entity.getDate());
        dto.setTaskId(entity.getTaskId());
        dto.setUserId(entity.getUserId());
        return dto;
    }
}
