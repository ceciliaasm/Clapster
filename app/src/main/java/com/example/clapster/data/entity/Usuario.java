package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuarios",
        indices = {
                @Index(value = "nombreUsuario", unique = true),
                @Index(value = "correo", unique = true)
        })
public class Usuario { //clase usuario

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nombreUsuario;
    public String correo;
    public String contrasena;
    public String usuarioFp;
    public String bio;
    public String web;
}
