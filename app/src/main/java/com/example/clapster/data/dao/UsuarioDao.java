package com.example.clapster.data.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.clapster.data.entity.Usuario;

@Dao
public interface UsuarioDao {

    @Insert
    /**
     * @param usuario se inserta el usuario*/
    long insertar(Usuario usuario);

    @Update
    /**
     * @param usuario se actualiza el usuario*/
    void actualizar(Usuario usuario);
//consultas
    @Query("SELECT * FROM usuarios WHERE nombreUsuario = :nombre LIMIT 1")
    Usuario buscarPorNombre(String nombre);

    @Query("SELECT * FROM usuarios WHERE id = :id")
    Usuario obtenerPorId(int id);

    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    Usuario buscarPorCorreo(String correo);
}