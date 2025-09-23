package com.example.demo.users.service;

import com.example.demo.shared.AbstractService;
import com.example.demo.users.model.dto.UserDto;
import com.example.demo.users.model.entity.user;
import com.example.demo.users.repository.IUserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService extends AbstractService <user, UserDto, Long>{

    public UserService(IUserRepository repository) {
        super(repository);
    }

    @Override
    protected user toEntity(UserDto dto) {
        user entity = new user();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        return entity;
    }

    @Override
    protected UserDto toDto(user entity) {
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        dto.setPassword(entity.getPassword());
        return dto;
    }
}
