package com.ms.peliculas.controller;

import com.ms.peliculas.service.PeliculasService;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Map;

@RestController
@RequestMapping("/pelicula")
public class PeliculasController {

    PeliculasService service;

    public PeliculasController(PeliculasService service) {
        this.service = service;
    }

    @GetMapping("/listar")
    public ArrayList<String> listar() {
        return service.listarTodas();
    }

    @PostMapping("/agregar")
    public String agregar(@RequestBody Map<String, String> body) {
        String nombre = body.get("nombre");
        return service.agregar(nombre);
    }

    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre) {
        return service.eliminar(nombre);
    }

    @PutMapping("/modificar")
    public String modificar(@RequestBody Map<String, String> body) {
        String nombreActual = body.get("nombreActual");
        String nuevoNombre = body.get("nuevoNombre");
        return service.actualizar(nombreActual, nuevoNombre);
    }

    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre) {
        return service.buscarPorNombre(nombre);
    }
}