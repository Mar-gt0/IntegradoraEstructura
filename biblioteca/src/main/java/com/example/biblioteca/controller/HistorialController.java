package com.example.biblioteca.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.dataEstructures.ArrayQueue;
import com.example.biblioteca.models.HistoryActions;
import com.example.biblioteca.models.Libro;
import com.example.biblioteca.models.Prestamo;
import com.example.biblioteca.service.HistoryService;
import com.example.biblioteca.service.LibroService;
import com.example.biblioteca.service.PrestamoService;

@RestController
@RequestMapping("/api/history")
public class HistorialController {

    private final HistoryService historyService;
    private final LibroService libroService;
    private final PrestamoService prestamoService;

    public HistorialController(HistoryService historyService, LibroService libroService, PrestamoService prestamoService) {
        this.historyService = historyService;
        this.libroService = libroService;
        this.prestamoService = prestamoService;
    }

    //   http://localhost:8080/api/history
    @GetMapping("")
    public String obtenerHistorial() {
        if (historyService.isEmpty()) {
            return "No hay acciones en el historial"; // Si no hay historial, decimos que no hay nada.
        }

        String resultado = "Historial de acciones: \n"; 

        //  recorremos el historial
        while (!historyService.isEmpty()) {
            
            HistoryActions h = historyService.pop();

            
            resultado += "Acción: " + h.getActionType() + ", UsuarioID: " + h.getUserId() + ", LibroID: " + h.getBookId() + "\n";
        }

        return resultado; // regresaamos todo el historial como texto
    }

    
    // http://localhost:8080/api/history/undo
    @PostMapping("/undo")
    public String deshacerUltimaAccion() {
        if (historyService.isEmpty()) {
            return "No hay acciones para deshacer";
        }

        HistoryActions h = historyService.pop();
        String tipo = h.getActionType();

        if (tipo.equals("CREATE_LOAN")) {
            // eliminar el prestamo
            Prestamo prestamo = prestamoService.buscarPrestamoPorId(h.getLoanId());
            if (prestamo != null) {
                prestamoService.buscarPrestamoPorId(prestamo.getId());
            }

            // regresar copia al libro
            Libro libro = libroService.buscarPorId(h.getBookId());
            if (libro != null) {
                libro.setCopiasDisponibles(h.getPreviousAvailableCopies());
            }

            return "Se deshizo la creación del préstamo. La copia volvió a estar disponible.";

        } else if (tipo.equals("ADD_TO_WAITLIST")) {
            Libro libro = libroService.buscarPorId(h.getBookId());
            if (libro != null) {
                ArrayQueue<Integer> original = libro.getColaEspera();
                ArrayQueue<Integer> nuevaCola = new ArrayQueue<>();

                // mover todos menos el usuario que vamos a eliminar
                while (!original.isEmpty()) {
                    int current = original.poll();
                    if (current != h.getUserId()) {
                        nuevaCola.offer(current);
                    }
                }

                libro.setColaEspera(nuevaCola);
            }

            return "Se deshizo la reserva del usuario en la lista de espera.";

        } else {
            return "La última acción no se puede deshacer";
        }
    }
}
