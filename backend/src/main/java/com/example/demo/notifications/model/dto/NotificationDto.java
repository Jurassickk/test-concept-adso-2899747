package com.example.demo.notifications.model.dto;

import com.example.demo.shared.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class NotificationDto extends BaseDto {
    private String message;
    private String status;
    private Long userId;
}
