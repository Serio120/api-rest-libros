// Repositorio (La Capa de Acceso a Datos)
// El repositorio es una interfaz que te da
// todos los métodos CRUD (Crear, Leer, Actualizar, Eliminar) sin que tengas que escribirlos tú mismo.

package com.example.api_rest.repository;

import com.example.api_rest.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {
    // Con solo extender JpaRepository, Spring nos regala los métodos:
    // save(), findById(), findAll(), deleteById(), y muchos más.
}