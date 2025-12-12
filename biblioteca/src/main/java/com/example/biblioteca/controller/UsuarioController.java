package com.example.biblioteca.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.models.Usuario;
import com.example.biblioteca.service.UsuarioService;

@RestController
@RequestMapping("/api/users")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    //localhost:8080/api/users
    // nombre  y id
    //     {
    //   "id": 1,
    //   "nombre": "marlen"
    // }

    @PostMapping("")
    public String agregarUsuario(@RequestBody Usuario usuario) {
        usuarioService.agregarUsuario(usuario);
        return "Usuario agregado: " + usuario.getNombre();
    }

    //localhost:8080/api/users
    @GetMapping("")
    public Usuario[] obtenerTodos() {
        return usuarioService.obtenerTodos();
    }


    //localhost:8080/api/users/1
    @GetMapping("/{id}")
    public Usuario obtenerUsuarioPorId(@PathVariable int id) {
        return usuarioService.buscarPorId(id);
    }


}
