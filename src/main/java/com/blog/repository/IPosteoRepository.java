package com.blog.repository;

import com.blog.model.Posteo;
import java.util.List;

public interface IPosteoRepository {
    List<Posteo> findAll();
    Posteo findById(Long id);
    void save(Posteo posteo);
}