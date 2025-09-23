package com.example.demo.users.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.users.model.dto.TeamDto;
import com.example.demo.users.model.entity.Team;
import com.example.demo.users.repository.ITeamRepository;
import org.springframework.stereotype.Service;

@Service
public class TeamService extends AbstractService<Team, TeamDto, Long> {

    public TeamService(ITeamRepository repository) {
        super(repository);
    }

    @Override
    protected Team toEntity(TeamDto dto) {
        Team entity = new Team();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    @Override
    protected TeamDto toDto(Team entity) {
        TeamDto dto = new TeamDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        return dto;
    }

}
