package com.blog.repository;

import com.blog.model.Posteo;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PosteoRepository implements IPosteoRepository {
    private final List<Posteo> posteos = new ArrayList<>();

    public PosteoRepository() {
        posteos.add(new Posteo(1L, "Primer Post", "Laura Lozada"));
        posteos.add(new Posteo(2L, "Segundo Post", "Carlos Pérez"));
    }

    @Override
    public List<Posteo> findAll() {
        return posteos;
    }

    @Override
    public Posteo findById(Long id) {
        return posteos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Posteo posteo) {
        long nextId = posteos.stream()
                .mapToLong(p -> p.getId() == null ? 0L : p.getId())
                .max()
                .orElse(0L) + 1;
        posteo.setId(nextId);
        posteos.add(posteo);
    }
}