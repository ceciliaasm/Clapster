package com.example.clapster.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.clapster.data.entity.Resena;

import java.util.List;

@Dao
public interface ResenaDao {

    @Insert
    void insertar(Resena resena); //añadir reseña

    @Update
    void actualizar(Resena resena); //actualizar reseña

    @Delete
    void borrar(Resena resena); //borrar reseña

    @Query("SELECT * FROM resenas ORDER BY fechaVista DESC") //mostrar todas las reseñas
    List<Resena> obtenerDiario();

    @Query("SELECT * FROM resenas WHERE favorita = 1") //mostrar las reseñas en las que se ha marcado favorita
    List<Resena> obtenerFavoritas();

    @Query("SELECT COUNT(*) FROM resenas") //contar reseñas
    int contar();

    @Query("SELECT AVG(estrellas) FROM resenas") //hacer la media de las reseñas para las estadisticas
    float notaMedia();
}
