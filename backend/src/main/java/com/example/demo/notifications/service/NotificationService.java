package com.example.demo.notifications.service;

import com.example.demo.notifications.model.entity.Notification;
import com.example.demo.notifications.repository.INotificationRepository;
import com.example.demo.notifications.iservice.INotificationService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService implements INotificationService {
    private final INotificationRepository notificationRepository;

    public NotificationService(INotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    @Override
    public Notification save(Notification notification) {
        return notificationRepository.save(notification);
    }
}
