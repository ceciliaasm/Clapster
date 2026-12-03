package com.example.clapster.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import com.example.clapster.data.entity.Pelicula;

@Dao
public interface PeliculaDao { //esto es para las consultas a la base de datos

    @Insert
    void insertar(Pelicula pelicula); //añadir pelicula

    @Insert
    void insertarTodas(List<Pelicula> peliculas); //añadir varias peliculas

    @Query("SELECT * FROM peliculas ORDER BY titulo") //mostrar todas las peliculas
    List<Pelicula> obtenerTodas();

    @Query("SELECT * FROM peliculas WHERE id = :id") //mostrar pelicula por id
    Pelicula obtenerPorId(int id);

    @Query("SELECT * FROM peliculas WHERE titulo LIKE '%' || :texto || '%'") //buscar pelicula por titulo
    List<Pelicula> buscar(String texto);

    @Query("SELECT COUNT(*) FROM peliculas") //contar peliculas
    int contar();
}
