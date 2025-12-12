package com.example.biblioteca.service;



import org.springframework.stereotype.Service;

import com.example.biblioteca.dataEstructures.ArrayQueue;
import com.example.biblioteca.dataEstructures.PrestamoSinglyLindekList;
import com.example.biblioteca.models.HistoryActions;
import com.example.biblioteca.models.Libro;
import com.example.biblioteca.models.Prestamo;
import com.example.biblioteca.models.Usuario;

@Service
public class PrestamoService {

    private PrestamoSinglyLindekList prestamos = new PrestamoSinglyLindekList();
    private final LibroService libroService;
    private final UsuarioService userService;
    private final HistoryService historyService;

    public PrestamoService(LibroService libroService, UsuarioService userService, HistoryService historyService) {
        this.libroService = libroService;
        this.userService = userService;
        this.historyService = historyService;
    }

  
    public Object crearPrestamo(int userId, int bookId) {
        Libro libro = libroService.buscarPorId(bookId);
        Usuario user = userService.buscarPorId(userId);

        if (libro == null || user == null) 
            return "Libro o usuario no encontrado";

        if (!libro.isActive()) 
            return "El libro no está activo";

        // CASO A:  hay copias si se puede crear préstamo
        if (libro.getCopiasDisponibles() > 0) {

            int nuevoId = prestamos.size() + 1;
            Prestamo p = new Prestamo(nuevoId, userId, bookId, "12-12-2025", "ACTIVE");

            prestamos.addPrestamo(p);

            int prev = libro.getCopiasDisponibles();
            libro.setCopiasDisponibles(prev - 1);

            // Historial
            HistoryActions h = new HistoryActions();
            h.setActionType("CREATE_LOAN");
            h.setUserId(userId);
            h.setBookId(bookId);
            h.setLoanId(nuevoId);
            h.setPreviousAvailableCopies(prev);

            historyService.push(h);

            return p;
        }

        // CASO B_ no hay copias y se agrega a la lista de espera
        ArrayQueue<Integer> q = libro.getColaEspera();
        q.offer(userId);

        HistoryActions h = new HistoryActions();
        h.setActionType("ADD_TO_WAITLIST");
        h.setUserId(userId);
        h.setBookId(bookId);

        historyService.push(h);

        return "No hay copias disponibles. Añadido a la lista de espera.";
    }

    // devolver prestamo buscado por el prestamo id
    public String devolverPrestamo(int loanId) {

        Prestamo prestamo = prestamos.containsId(loanId);

        if (prestamo == null)
            return "Préstamo no encontrado";

        if (prestamo.getEstado().equals("RETURNED"))
            return "Este préstamo ya fue devuelto";

        // 2) Marcar el préstamo como devuelto:
        prestamo.setEstado("RETURNED");

        Libro libro = libroService.buscarPorId(prestamo.getLibroId());

        // CASO A: waitlist NO está vacía (MAS LARGO) (hay espera) 
        if (!libro.getColaEspera().isEmpty()) {

            
            int nextUserId = libro.getColaEspera().getElementAt(0);
            libro.getColaEspera().poll(); // eliminar primero en cola

            int nuevoId = prestamos.size() + 1;

            Prestamo nuevoPrestamo = new Prestamo(
                nuevoId, 
                nextUserId, 
                libro.getId(), 
                "12-12-2025", 
                "Active"
            );

            prestamos.addPrestamo(nuevoPrestamo);

            return "Préstamo devuelto. Otro usuario tomó automáticamente la copia.";
        }

        // CASO B:  waitlist está vacía (no hay espera)
        libro.setCopiasDisponibles(libro.getCopiasDisponibles() + 1);

        return "Préstamo devuelto correctamente.";
    }

    // obtener por prstamos activos
    public PrestamoSinglyLindekList obtenerPrestamosActivos() {

        PrestamoSinglyLindekList activos = new PrestamoSinglyLindekList();

        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo p = prestamos.get(i);
            if (p.getEstado().equals("ACTIVE")) {
                activos.addPrestamo(p);
            }
        }
        return activos;
    }


    public PrestamoSinglyLindekList obtenerPrestamosPorUsuario(int userId) {

        PrestamoSinglyLindekList userPrestamos = new PrestamoSinglyLindekList();

        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo p = prestamos.get(i);
            if (p.getUsuarioId() == userId) {
                userPrestamos.addPrestamo(p);
            }
        }
        return userPrestamos;
    }

    public Prestamo buscarPrestamoPorId(int loanId) {
    return prestamos.containsId(loanId); 
}


}
