package com.example.demo.users.model.dto;

import com.example.demo.shared.BaseDto;
import lombok.Data;

@Data
public class TeamDto extends BaseDto {

    private String name;
    private String description;

}
