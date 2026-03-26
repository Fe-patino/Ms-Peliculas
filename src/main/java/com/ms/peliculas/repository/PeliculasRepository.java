package com.ms.peliculas.repository;
import java.util.ArrayList;

import org.springframework.stereotype.Repository;

@Repository
public class PeliculasRepository {


    ArrayList<String> peliculas = new ArrayList<>();

    public ArrayList<String> getPeliculas() {
        return peliculas;
    }

    public void agregar(String nombre) {
        peliculas.add(nombre);
    }

    public void eliminar(String nombre) {
        peliculas.remove(nombre);
    }

    public void actualizar(String nombreActual, String nuevoNombre) {
        int index = peliculas.indexOf(nombreActual);
        peliculas.set(index, nuevoNombre);
    }


}
