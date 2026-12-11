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

        long juegoshambre = pelicula(db, "Los juegos del hambre",
                "En Panem, Katniss Everdeen se ofrece voluntaria para participar en unos juegos a muerte televisados, donde deberá luchar por sobrevivir.",
                143, "2012-04-12", "Gary Ross", "juegoshambre");
        asignar(db, juegoshambre, thriller, ciencia);

        long blade = pelicula(db, "Turning Red",
"La adolescente Mei, de 13 años, se convierte en un panda rojo gigante cada vez que se pone muy nerviosa.",117, "2022-03-11", "Domee Shi","turningred");
        asignar(db, blade, ciencia, thriller);

        long PWMV = pelicula(db, "Gente que conocemos en vacaciones",
                "Poppy y Alex, dos mejores amigos con personalidades opuestas, comienzan a descubrir que su amistad de años podría convertirse en amor.",
                117, "2026-01-09", "Brett Haley", "pwmv");
        asignar(db, PWMV, comedia, romance);
        long getout = pelicula(db, "Déjame salir",
                "Un joven afroamericano visita durante el fin de semana a los padres blancos de su novia, y su creciente inquietud ante la acogida que recibe acaba llegando a un punto crítico.",
                104, "2017-01-23", "Jordan Peele", "getout");
        asignar(db, getout, thriller);
        long obssesion = pelicula(db, "Obsession",
                "El anhelo romántico desesperado de un hombre por su amor platónico desencadena un hechizo siniestro en el perturbador debut de Curry Barker",
                108, "2025-09-06", "Curry Barker", "obssesion");
        asignar(db, obssesion, thriller);
        long whitechicks = pelicula(db, "Dos rubias de pelo en pecho",
                "Dos agentes del FBI caídos en desgracia van de incógnito para proteger a las herederas de un hotel, las hermanas Wilson, de un complot de secuestro.",
                109, "2004-06-23", "Keenen Ivory Wayans", "whitechicks");
        asignar(db, whitechicks, comedia);
        long xmen = pelicula(db, "X-Men",
                "En un mundo en el que los mutantes (humanos superpoderosos evolucionados) existen y son discriminados, se forman dos grupos para un enfrentamiento inevitable: la Hermandad supremacista y los X-Men pacifistas.",
                104, "2004-07-12", "Bryan Singer", "xmen");
        asignar(db, xmen, ciencia);
    }

    private static long genero(AppDatabase db, String nombre) {
        Genero g = new Genero();
        g.nombre = nombre;
        return db.generoDao().insertar(g);
    }



    private static void asignar(AppDatabase db, long peliculaId, long... generos) {
        for (long generoId : generos) {
            PeliculaGenero pg = new PeliculaGenero();
            pg.peliculaId = (int) peliculaId;
            pg.generoId = (int) generoId;
            db.peliculaGeneroDao().insertar(pg);
        }
    }
    private static long pelicula(AppDatabase db, String titulo, String sinopsis,
                                 int duracion, String fechaEstreno, String director,
                                 String portada) {
        Pelicula p = new Pelicula();
        p.titulo = titulo;
        p.sinopsis = sinopsis;
        p.portada = portada;
        p.duracion = duracion;
        p.fechaEstreno = fechaEstreno;
        p.director = director;
        return db.peliculaDao().insertar(p);
    }
}