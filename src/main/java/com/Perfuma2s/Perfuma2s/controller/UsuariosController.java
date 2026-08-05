package com.Perfuma2s.Perfuma2s.controller;

import com.Perfuma2s.Perfuma2s.model.Usuarios;
import com.Perfuma2s.Perfuma2s.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController
{
    @Autowired
    private UsuariosRepository UsuariosRepository;

    @GetMapping
    public List<Usuarios> getAll()


    {
        return UsuariosRepository.findAll();
    }

    @GetMapping("/{id}")
    public Usuarios getById(@PathVariable Long id)

    {
        return UsuariosRepository.findById(id).orElse(null);
    }

}
