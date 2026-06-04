package org.metaphorce.vista;

import org.metaphorce.modelo.GestorPelicula;
import org.metaphorce.modelo.Pelicula;

public class Main {
    public static void main(String[] args) {
        // Se crea la instancia del gestor de peliculas
        GestorPelicula gestorPelicula = new GestorPelicula();

        // Se crean las instancias de los objetos de peliculas
        Pelicula pelicula1 = new Pelicula(1, "One Battle After Another", true);
        Pelicula pelicula2 = new Pelicula(2, "Anora", false);
        Pelicula pelicula3 = new Pelicula(3, "Oppenheimer", false);
        Pelicula pelicula4 = new Pelicula(4, "Everything Everywhere All at Once", true);
        Pelicula pelicula5 = new Pelicula(5, "Moonlight", false);

        // Se agregan las peliculas a la lista
        gestorPelicula.agregarPelicula(pelicula1);
        gestorPelicula.agregarPelicula(pelicula2);
        gestorPelicula.agregarPelicula(pelicula3);
        gestorPelicula.agregarPelicula(pelicula4);
        gestorPelicula.agregarPelicula(pelicula5);

        // Eliminar una película: se elimina la pelicula4 (Everything Everywhere All at Once)
        gestorPelicula.eliminarPelicula(4);

        // Marcar una película como activa: se marca la pelicula2 como activa
        gestorPelicula.marcarPeliculaComoDisponible(2);

        // Mostrar la lista de películas no disponibles
        System.out.println(gestorPelicula.obtenerPeliculasNoDisponibles());

    }
}