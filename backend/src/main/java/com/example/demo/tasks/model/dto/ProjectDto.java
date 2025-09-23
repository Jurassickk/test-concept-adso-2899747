package com.example.demo.tasks.model.dto;

import com.example.demo.shared.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ProjectDto extends BaseDto {
    private String name;
    // Agrega otros campos relevantes
}
