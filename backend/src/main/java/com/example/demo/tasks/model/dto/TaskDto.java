package com.example.demo.tasks.model.dto;

import com.example.demo.shared.BaseDto;

public class TaskDto extends BaseDto {
    private String title;
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
