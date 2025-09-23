package com.example.demo.notifications.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.shared.IRepository;
import com.example.demo.notifications.model.entity.Notification;
import com.example.demo.notifications.model.dto.NotificationDto;
import org.springframework.stereotype.Service;

@Service
public class NotificationService extends AbstractService<Notification, NotificationDto, Long> {
    public NotificationService(IRepository<Notification, Long> repository) {
        super(repository);
    }

    @Override
    protected Notification toEntity(NotificationDto dto) {
        Notification entity = new Notification();
        entity.setId(dto.getId());
        entity.setMessage(dto.getMessage());
        entity.setStatus(dto.getStatus());
        entity.setUserId(dto.getUserId());
        return entity;
    }

    @Override
    protected NotificationDto toDto(Notification entity) {
        NotificationDto dto = new NotificationDto();
        dto.setId(entity.getId());
        dto.setMessage(entity.getMessage());
        dto.setStatus(entity.getStatus());
        dto.setUserId(entity.getUserId());
        return dto;
    }
}
