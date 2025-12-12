package com.example.biblioteca.service;


import org.springframework.stereotype.Service;

import com.example.biblioteca.dataEstructures.ArrayQueue;
import com.example.biblioteca.dataEstructures.SinglyLinkedList;
import com.example.biblioteca.models.Libro;

@Service
public class LibroService {

    public SinglyLinkedList catalogo = new SinglyLinkedList();

    public void agregarLibro(Libro libro) {
        ArrayQueue<Integer> q= new ArrayQueue<>();
        libro.setColaEspera(q);
        catalogo.addBook(libro);
    }

    public Libro[] obtenerTodos() {
        return catalogo.obtenerTodos();
    }
    
    public Libro buscarPorId(int id) {
        return catalogo.containsId(id);
    }

    public boolean actualizarLibro(int id, String nuevoTitulo) {
        return catalogo.actualizarLibro(id, nuevoTitulo);
    }

    public boolean actualizarStatus(int id, boolean nuevoActive) {
    Libro libro = catalogo.containsId(id); // buscar libro en la lista
    if (libro != null) {
        libro.setActive(nuevoActive); // 
        return true;
    }
    return false;
    }
    
    public Libro buscarPorTitulo(String titulo, String categoria) {
        return catalogo.containsTitle(titulo, categoria);
    }

   
}
