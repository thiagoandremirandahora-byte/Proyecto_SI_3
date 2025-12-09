package com.uns.dao;

import java.util.List;

public interface DAO<T> {
    void create(T entity);
    void update(T entity);
    void delete(Object id);
    T findById(Object id);
    List<T> findAll();
}