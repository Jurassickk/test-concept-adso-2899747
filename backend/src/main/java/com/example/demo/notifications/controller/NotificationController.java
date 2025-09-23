package com.example.demo.notifications.controller;

import com.example.demo.shared.AbstractController;
import com.example.demo.shared.IService;
import com.example.demo.notifications.model.dto.NotificationDto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notification")
public class NotificationController extends AbstractController<NotificationDto, Long> {
    public NotificationController(IService<NotificationDto, Long> service) {
        super(service);
    }
}
