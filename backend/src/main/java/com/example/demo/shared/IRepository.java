package com.example.demo.shared;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IRepository <T, ID> extends JpaRepository<T, ID> {
}
