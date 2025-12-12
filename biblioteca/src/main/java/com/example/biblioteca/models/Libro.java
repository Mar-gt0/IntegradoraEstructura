package com.example.biblioteca.models;

import com.example.biblioteca.dataEstructures.ArrayQueue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private String categoria;
    private int totalCopias;
    private int copiasDisponibles;
    private boolean active;
    private ArrayQueue<Integer> colaEspera = new ArrayQueue<>();
    public Libro(int id, String titulo, String autor, String categoria, int totalCopias, int copiasDisponibles,
            boolean active, ArrayQueue<Integer> colaEspera) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.totalCopias = totalCopias;
        this.copiasDisponibles = copiasDisponibles;
        this.active = active;
        this.colaEspera = colaEspera;
    }
    public Libro() {
    }

    

}
