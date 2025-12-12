package com.example.biblioteca.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.models.Libro;
import com.example.biblioteca.service.LibroService;

@RestController
@RequestMapping("/api/books")

public class LibroController {

    private final LibroService libroservice;

    public LibroController(LibroService libroservice) {
        this.libroservice = libroservice;
    }

    // FLUJO A: GESTIONDE LIBROS -----------------
    // agregar o registr libro
    //  localhost:8080/api/books
//         {
//   "id": 1,
//   "titulo": "blancanieves",
//   "autor": "yomera",
//   "categoria": "cuentos",
//   "totalCopias": 5,
//   "copiasDisponibles": 5,
//   "active": true
// }

    @PostMapping("") 
    public String agregarLibro(@RequestBody Libro libro) {
        libroservice.agregarLibro(libro);
        return "Libro agregado: " + libro.getTitulo();
    }

    // devolver una lista de los libros
    // localhost:8080/api/books
    @GetMapping("")
        public Libro[] obtenerTodos() {
            return libroservice.obtenerTodos();
        }


    // buscar por id
    // localhost:8080/api/books/1
    @GetMapping("/{id}")
    public Libro obtenerLibroPorId(@PathVariable int id) {
        return libroservice.buscarPorId(id);
    }

    

    // actualiza el titulo lubro buscando por id    
    // // localhost:8080/api/books/1  y en el bodi le cambiamos el nuevo titulo en el mismo body
    @PutMapping("/{id}")
    public String actualizarLibro(@PathVariable int id, @RequestBody Libro libro) {
        boolean actualizado = libroservice.actualizarLibro(id, libro.getTitulo());
        if (actualizado != false) {
            return "Libro actualizado correctamente" ;
        }else{
            return "Libro no encontrado";
        }
        
    }
    

    // actualiza el estado de un librobuscado por su id
    //  http://localhost:8080/api/books/1/status?active=false
    @PatchMapping("/{id}/status")
    public String actualizarStatus(@PathVariable int id, @RequestParam boolean active) {
        boolean actualizado = libroservice.actualizarStatus(id, active);
        if (actualizado != false) {
            return "El estatus del libro con id " + id + " fue actualizado a " + active;
        }else{
            return "Libro no encontrado";
        }

    }


            // buscar libro por título
            //   http://localhost:8080/api/books/search?title=yalocambie&categoria=Cuentos
        @GetMapping("/search")
        public String obtenerLibroPorTitulo(@RequestParam String title, @RequestParam String categoria) {
            Libro libro = libroservice.buscarPorTitulo(title, categoria);

            if (libro != null) {
                return "El libro '" + libro.getTitulo() + "' está en el catálogo";
            } else {
                return "El libro con título '" + title + "' no se encontró";
            }
        }


     
}


