package com.example.demo.notifications.model.dto;

import com.example.demo.shared.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class TaskHistoryDto extends BaseDto {
    private String action;
    private LocalDateTime date;
    private Long taskId;
    private Long userId;
}
