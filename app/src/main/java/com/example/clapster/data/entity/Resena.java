package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "resenas",
        foreignKeys = {
                @ForeignKey(entity = Usuario.class,
                        parentColumns = "id",
                        childColumns = "usuarioId",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(entity = Pelicula.class,
                        parentColumns = "id",
                        childColumns = "peliculaId",
                        onDelete = ForeignKey.CASCADE)
        },
        indices = {
                @Index("usuarioId"),
                @Index("peliculaId")
        })
public class Resena { //clase reseña

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int usuarioId;
    public int peliculaId;
    public float estrellas;
    public String texto;
    public String fechaVista;
    public boolean vistaDeNuevo;
    public boolean spoilers;
    public boolean favorita;
}