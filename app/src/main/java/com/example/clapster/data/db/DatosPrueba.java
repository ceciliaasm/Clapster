package com.example.clapster.data.db;

import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.data.entity.PeliculaGenero;

//DATOS DE PRUEBA
public class DatosPrueba {

    public static void cargarSiVacia(AppDatabase db) {
        if (db.peliculaDao().contar() > 0) return;

        long drama = genero(db, "Drama");
        long thriller = genero(db, "Thriller");
        long ciencia = genero(db, "Ciencia ficción");
        long comedia = genero(db, "Comedia");
        long romance = genero(db, "Romance");

        long parasitos = pelicula(db, "Parásitos",
                "Una familia humilde se infiltra poco a poco en la vida de una familia rica.",
                132, "2019-05-30", "Bong Joon-ho");
        asignar(db, parasitos, drama, thriller, comedia);

        long blade = pelicula(db, "Blade Runner",
                "Un cazador de androides persigue a unos replicantes fugados en una ciudad futurista.",
                117, "1982-06-25", "Ridley Scott");
        asignar(db, blade, ciencia, thriller);

        long amelie = pelicula(db, "Amélie",
                "Una joven parisina decide mejorar en secreto la vida de quienes la rodean.",
                122, "2001-04-25", "Jean-Pierre Jeunet");
        asignar(db, amelie, comedia, romance);
    }

    private static long genero(AppDatabase db, String nombre) {
        Genero g = new Genero();
        g.nombre = nombre;
        return db.generoDao().insertar(g);
    }

    private static long pelicula(AppDatabase db, String titulo, String sinopsis,
                                 int duracion, String fechaEstreno, String director) {
        Pelicula p = new Pelicula();
        p.titulo = titulo;
        p.sinopsis = sinopsis;
        p.portada = "";
        p.duracion = duracion;
        p.fechaEstreno = fechaEstreno;
        p.director = director;
        return db.peliculaDao().insertar(p);
    }

    private static void asignar(AppDatabase db, long peliculaId, long... generos) {
        for (long generoId : generos) {
            PeliculaGenero pg = new PeliculaGenero();
            pg.peliculaId = (int) peliculaId;
            pg.generoId = (int) generoId;
            db.peliculaGeneroDao().insertar(pg);
        }
    }
}