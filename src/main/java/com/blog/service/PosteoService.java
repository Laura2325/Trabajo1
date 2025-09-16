package com.blog.service;

import com.blog.model.Posteo;
import com.blog.repository.IPosteoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PosteoService implements IServicePosteo {

    private final IPosteoRepository posteoRepository;

    public PosteoService(IPosteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> findAll() {
        return posteoRepository.findAll();
    }

    @Override
    public Posteo findById(Long id) {
        return posteoRepository.findById(id);
    }

    @Override
    public void save(Posteo posteo) {
        posteoRepository.save(posteo);
    }
}