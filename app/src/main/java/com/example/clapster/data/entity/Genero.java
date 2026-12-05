package com.example.clapster.data.entity;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "generos",
        indices = @Index(value = "nombre", unique = true))
public class Genero { //clase género

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nombre;
}