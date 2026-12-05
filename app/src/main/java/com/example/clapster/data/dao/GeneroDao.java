package com.example.clapster.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.clapster.data.entity.Genero;

import java.util.List;

@Dao
public interface GeneroDao { //Género de la película

    @Insert
    long insertar(Genero genero);

    @Query("SELECT * FROM generos ORDER BY nombre")
    List<Genero> obtenerTodos();
}