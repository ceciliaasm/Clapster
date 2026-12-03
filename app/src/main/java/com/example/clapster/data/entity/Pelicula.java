package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "peliculas")
public class Pelicula { //clase pelicula con sus atributos

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String titulo;
    public String sinopsis;
    public String portada;
    public int duracion;
    public String fechaEstreno;
    public String director;
}
