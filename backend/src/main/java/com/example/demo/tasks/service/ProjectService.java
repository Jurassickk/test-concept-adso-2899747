package com.example.demo.tasks.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.tasks.model.entity.Project;
import com.example.demo.tasks.model.dto.ProjectDto;
import com.example.demo.shared.IRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectService extends AbstractService<Project, ProjectDto, Long> {
    public ProjectService(IRepository<Project, Long> repository) {
        super(repository);
    }

    @Override
    protected Project toEntity(ProjectDto dto) {
        Project entity = new Project();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        // Mapea otros campos relevantes
        return entity;
    }

    @Override
    protected ProjectDto toDto(Project entity) {
        ProjectDto dto = new ProjectDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        // Mapea otros campos relevantes
        return dto;
    }
}
