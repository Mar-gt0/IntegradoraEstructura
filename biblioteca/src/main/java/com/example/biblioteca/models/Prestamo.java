package com.example.biblioteca.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {
    private int id;
    private int libroId;
    private int UsuarioId;
    private String fecha;
    private String estado;  // "ACTIVE" o "RETURNED"


}
