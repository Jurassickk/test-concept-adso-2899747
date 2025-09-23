package com.example.demo.shared;

import java.util.List;

public interface IService <T, ID>{

    T save(T dto);
    T update(ID id, T dto);
    void delete(ID id);
    T findById(ID id);
    List<T> findAll();
}
