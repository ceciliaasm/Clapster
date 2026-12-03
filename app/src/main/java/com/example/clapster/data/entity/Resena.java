package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "resenas",
        foreignKeys = @ForeignKey(entity = Pelicula.class, //relacion con pelicula con una foreign key
                parentColumns = "id",//id debe ser un id de pelicula
                childColumns = "peliculaId",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("peliculaId"))
public class Resena {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int peliculaId;
    public float estrellas;
    public String texto;
    public String fechaVista;
    public boolean vistaDeNuevo;
    public boolean spoilers;
    public boolean favorita;
}