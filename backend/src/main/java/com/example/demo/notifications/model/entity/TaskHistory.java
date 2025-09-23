package com.example.demo.notifications.model.entity;

import com.example.demo.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "taskHistory", schema = "notifications")
public class TaskHistory extends BaseEntity {

    @Column(nullable = false, length = 50)
    private String action;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private Long taskId;

    @Column(nullable = false)
    private Long userId;
}
