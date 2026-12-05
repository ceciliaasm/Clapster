package com.example.clapster.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.data.entity.PeliculaGenero;

import java.util.List;

@Dao
public interface PeliculaGeneroDao { //es para las consultas a la base de datos sobre el género de la película

    @Insert
    /**
     * @param peliculaGenero se inserta el género de la película*/
    void insertar(PeliculaGenero peliculaGenero);

    //consultas
    @Query("SELECT g.* FROM generos g " +
            "INNER JOIN pelicula_genero pg ON g.id = pg.generoId " +
            "WHERE pg.peliculaId = :peliculaId ORDER BY g.nombre")
    List<Genero> generosDePelicula(int peliculaId);

    @Query("SELECT p.* FROM peliculas p " +
            "INNER JOIN pelicula_genero pg ON p.id = pg.peliculaId " +
            "WHERE pg.generoId = :generoId ORDER BY p.titulo")
    List<Pelicula> peliculasDeGenero(int generoId);
}