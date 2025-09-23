package com.example.demo.notifications.iservice;

import com.example.demo.notifications.model.entity.Notification;
import java.util.List;

public interface INotificationService {
    List<Notification> findAll();
    Notification save(Notification notification);
}
