package com.blog.service;

import com.blog.model.Posteo;
import java.util.List;

public interface IServicePosteo {
    List<Posteo> findAll();
    Posteo findById(Long id);
    void save(Posteo posteo);
}