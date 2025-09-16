package com.blog.controller;

import com.blog.model.Posteo;
import com.blog.service.IServicePosteo;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {

    private final IServicePosteo service;

    public PosteoController(IServicePosteo service) {
        this.service = service;
    }

    @GetMapping
    public List<Posteo> getAllPosteos() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Posteo getPosteoById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/crear")
    public String crearPosteo(@RequestBody Posteo posteo) {
        service.save(posteo);
        return "Posteo creado con éxito";
    }
}