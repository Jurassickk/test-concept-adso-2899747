package com.example.demo.notifications.repository;

import com.example.demo.notifications.model.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface INotificationRepository extends JpaRepository<Notification, Long> {
}
