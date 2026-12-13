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

    @Query("SELECT * FROM resenas WHERE usuarioId = :usuarioId ORDER BY fechaVista DESC")
    List<Resena> obtenerDiario(int usuarioId); //funcióón para el diario (próximamente)

    @Query("SELECT * FROM resenas WHERE usuarioId = :usuarioId AND peliculaId = :peliculaId LIMIT 1")
    Resena buscar(int usuarioId, int peliculaId);

    @Query("SELECT * FROM resenas WHERE usuarioId = :usuarioId AND favorita = 1")
    List<Resena> obtenerFavoritas(int usuarioId); //funcióón para añadir a favoritos (próximamente)

    @Query("SELECT COUNT(*) FROM resenas WHERE usuarioId = :usuarioId")
    int contarDeUsuario(int usuarioId);

    @Query("SELECT AVG(estrellas) FROM resenas WHERE usuarioId = :usuarioId")
    float notaMedia(int usuarioId);
}