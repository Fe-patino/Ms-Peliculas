package com.ms.peliculas.service;
import com.ms.peliculas.repository.PeliculasRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class PeliculasService {

    PeliculasRepository repository;

    public PeliculasService(PeliculasRepository repository) {
        this.repository = repository;
    }

    public ArrayList<String> listarTodas() {
        return repository.getPeliculas();
    }

    public String agregar(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return "El nombre de la película no puede ser vacío";
        }
        if (repository.getPeliculas().contains(nombre)) {
            return "La película ya existe";
        }
        repository.agregar(nombre);
        return "Película agregada correctamente";
    }

    public String eliminar(String nombre) {
        if (!repository.getPeliculas().contains(nombre)) {
            return "Película no encontrada";
        }
        repository.eliminar(nombre);
        return "Película eliminada correctamente";
    }

    public String actualizar(String nombreActual, String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.isEmpty()) {
            return "El nuevo nombre no puede ser vacío";
        }
        if (!repository.getPeliculas().contains(nombreActual)) {
            return "Película no encontrada";
        }
        if (repository.getPeliculas().contains(nuevoNombre)) {
            return "La película ya existe";
        }
        repository.actualizar(nombreActual, nuevoNombre);
        return "Película actualizada correctamente";
    }

    public String buscarPorNombre(String nombre) {
        if (!repository.getPeliculas().contains(nombre)) {
            return "Película no encontrada";
        }
        return "Película encontrada: " + nombre;
    }
}






