package com.example.biblioteca.controller;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.dataEstructures.ArrayQueue;
import com.example.biblioteca.models.Libro;
import com.example.biblioteca.models.Usuario;
import com.example.biblioteca.service.LibroService;
import com.example.biblioteca.service.UsuarioService;


@RestController
@RequestMapping("/api/reservations")
public class ReservasController {

    private final LibroService libroService;
    private final UsuarioService usuarioService;

    public ReservasController(LibroService libroService, UsuarioService usuarioService) {
        this.libroService = libroService;
        this.usuarioService = usuarioService;
    }

    // 
    //  http://localhost:8080/api/reservations/book/1
    @GetMapping("/book/{bookId}")
    public String obtenerListaEspera(@PathVariable int bookId) {
        Libro libro = libroService.buscarPorId(bookId);
        if (libro == null) {
            return "Libro no encontrado";
        }

        ArrayQueue<Integer> cola = libro.getColaEspera();

        if (cola.isEmpty()) {
            return "No hay usuarios en la lista de espera";
        }

        // Construimos la lista simple con texto
        String resultado = "Lista de espera del libro " + libro.getId() + ":\n";
        for (int i = 0; i < cola.Size(); i++) {
            int userId = cola.getElementAt(i);
            Usuario u = usuarioService.buscarPorId(userId);
            String nombreUsuario;
            if (u != null) {
                nombreUsuario = u.getNombre();
            } else {
                nombreUsuario = "Desconocido";
            }
            resultado += (i + 1) + ". " + nombreUsuario + " (ID: " + userId + ")\n";
        }

        return resultado;
    }

    //  /api/reservations?userId=1&bookId=1
    @DeleteMapping("")
    public String cancelarReserva(@RequestParam int userId, @RequestParam int bookId) {
        Libro libro = libroService.buscarPorId(bookId);
        if (libro == null) {
            return "Libro no encontrado";
        }

        ArrayQueue<Integer> original = libro.getColaEspera();
        ArrayQueue<Integer> nuevaCola = new ArrayQueue<>();

        boolean encontrado = false;
        while (!original.isEmpty()) {
            int current = original.poll();
            if (current != userId) {
                nuevaCola.offer(current);
            } else {
                encontrado = true;
            }
        }

        libro.setColaEspera(nuevaCola);

        if (encontrado) {
            return "Se eliminó al usuario de la lista de espera";
        } else {
            return "El usuario no estaba en la lista de espera";
        }
    }
}
