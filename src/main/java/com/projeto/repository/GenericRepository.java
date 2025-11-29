package com.projeto.repository;

import com.projeto.model.BaseEntity;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface GenericRepository<T extends BaseEntity> {
    T save(T entity) throws SQLException;
    List<T> findAll() throws SQLException;
    Optional<T> findById(Long id) throws SQLException;
}