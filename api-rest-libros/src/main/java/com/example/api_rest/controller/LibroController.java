// Controlador (La API REST)
// El controlador expone tu lógica a través de URLs (endpoints) para que otras aplicaciones puedan consumir tus datos y funcionalidades a través de HTTP.
// Aquí defines qué hacer cuando alguien hace una petición GET, POST, PUT o DELETE a ciertas URLs de tu API.


package com.example.api_rest.controller;

import com.example.api_rest.model.Libro;
import com.example.api_rest.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroRepository libroRepository;

    // Endpoint para CREAR un nuevo libro (POST)
    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro) {
        return libroRepository.save(libro);
    }

    // Endpoint para LEER todos los libros (GET)
    @GetMapping
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    // Endpoint para LEER un libro por ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerLibroPorId(@PathVariable int id) {
        Optional<Libro> libro = libroRepository.findById(id);
        return libro.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Endpoint para ACTUALIZAR un libro por ID (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(@PathVariable int id, @RequestBody Libro libroDetalles) {
        return libroRepository.findById(id)
                .map(libroExistente -> {
                    libroExistente.setIsbn(libroDetalles.getIsbn());
                    libroExistente.setTitulo(libroDetalles.getTitulo());
                    libroExistente.setAutor(libroDetalles.getAutor());
                    libroExistente.setAñoPublicacion(libroDetalles.getAñoPublicacion());
                    return ResponseEntity.ok(libroRepository.save(libroExistente));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Endpoint para ELIMINAR un libro por ID (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable int id) {
        return libroRepository.findById(id)
                .map(libro -> {
                    libroRepository.delete(libro);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}