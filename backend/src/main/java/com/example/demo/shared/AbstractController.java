package com.example.demo.shared;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public abstract class AbstractController<D, ID> {

    protected final IService<D, ID> service;

    @PostMapping
    public D create(@RequestBody D dto) {
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public D update(@PathVariable ID id, @RequestBody D dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable ID id) {
        service.delete(id);
    }

    @GetMapping("/{id}")
    public D getById(@PathVariable ID id) {
        return service.findById(id);
    }

    @GetMapping
    public List<D> getAll() {
        return service.findAll();
    }
}
