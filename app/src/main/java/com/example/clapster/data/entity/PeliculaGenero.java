package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

@Entity(tableName = "pelicula_genero",
        primaryKeys = {"peliculaId", "generoId"},
        foreignKeys = {
                @ForeignKey(entity = Pelicula.class,
                        parentColumns = "id",
                        childColumns = "peliculaId",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(entity = Genero.class,
                        parentColumns = "id",
                        childColumns = "generoId",
                        onDelete = ForeignKey.CASCADE)
        },
        indices = @Index("generoId"))
public class PeliculaGenero { //clase género de la película

    public int peliculaId;
    public int generoId;
}