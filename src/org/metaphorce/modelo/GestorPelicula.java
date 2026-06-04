package org.metaphorce.modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorPelicula {
    public List<Pelicula> peliculas = new ArrayList<>();

    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public void eliminarPelicula(int id) {
        peliculas.removeIf(pelicula -> pelicula.getId() == id);
    }

    public List<Pelicula> obtenerPeliculas() {
        return peliculas;
    }

    public List<Pelicula> obtenerPeliculasDisponibles() {
        return peliculas.stream().filter(Pelicula::isDisponible).toList();
    }

    public List<Pelicula> obtenerPeliculasNoDisponibles() {
        return peliculas.stream().filter(pelicula -> !pelicula.isDisponible()).toList();
    }

    public void marcarPeliculaComoDisponible(int id) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getId() == id) {
                pelicula.setDisponible(true);
                return;
            }
        }
    }
}
