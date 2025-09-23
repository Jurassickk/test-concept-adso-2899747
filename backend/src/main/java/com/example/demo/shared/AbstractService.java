package com.example.demo.shared;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RequiredArgsConstructor
@Transactional
public abstract class AbstractService <E extends BaseEntity, D extends BaseDto, ID>
        implements IService<D, ID> {

    protected final IRepository<E, ID> repository;

    protected abstract E toEntity(D dto);
    protected abstract D toDto(E entity);

    @Override
    public D save(D dto) {
        E entity = toEntity(dto);
        return toDto(repository.save(entity));
    }

    @Override
    public D update(ID id, D dto) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entity not found"));
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(ID id) {
        repository.deleteById(id);
    }

    @Override
    public D findById(ID id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Entity not found"));
    }

    @Override
    public List<D> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

}
