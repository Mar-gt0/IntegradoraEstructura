package com.example.biblioteca.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.dataEstructures.PrestamoSinglyLindekList;
import com.example.biblioteca.service.PrestamoService;


@RestController
@RequestMapping("/api/loans")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

 
   // http://localhost:8080/api/loans?userId=1&bookId=1
    @PostMapping("")
    public Object crearPrestamo(@RequestParam int userId, @RequestParam int bookId) {
        return prestamoService.crearPrestamo(userId, bookId);
    }

   
    //  http://localhost:8080/api/loans/1/return
    @PostMapping("/{loanId}/return")
    public String devolverPrestamo(@PathVariable int loanId) {
        return prestamoService.devolverPrestamo(loanId);
    }

   
    //  http://localhost:8080/api/loans/active
    @GetMapping("/active")
    public PrestamoSinglyLindekList obtenerPrestamosActivos() {
        return prestamoService.obtenerPrestamosActivos();
    }


    //  http://localhost:8080/api/loans/user/1
    @GetMapping("/user/{userId}")
    public PrestamoSinglyLindekList obtenerPrestamosPorUsuario(@PathVariable int userId) {
        return prestamoService.obtenerPrestamosPorUsuario(userId);
    }
}
