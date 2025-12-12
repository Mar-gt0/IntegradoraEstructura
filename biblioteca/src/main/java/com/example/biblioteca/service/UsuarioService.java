package com.example.biblioteca.service;


import org.springframework.stereotype.Service;

import com.example.biblioteca.dataEstructures.UsuarioSinglyLinkedList;
import com.example.biblioteca.models.Usuario;

@Service
public class UsuarioService {
    private UsuarioSinglyLinkedList catalogoUsuarios = new UsuarioSinglyLinkedList();

     public void agregarUsuario(Usuario usuario) {
        catalogoUsuarios.addUser(usuario); 
    }

    public Usuario[] obtenerTodos() {
        return catalogoUsuarios.obtenerTodos();
    }

    public Usuario buscarPorId(int id) {
        return (Usuario) catalogoUsuarios.containsId(id);
    }


}
