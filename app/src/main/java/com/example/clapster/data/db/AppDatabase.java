package com.example.clapster.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.clapster.data.dao.PeliculaDao;
import com.example.clapster.data.dao.ResenaDao;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.data.entity.Resena;

@Database(entities = {Pelicula.class, Resena.class},
        version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PeliculaDao peliculaDao(); //te entrega el DAO de pelicula
    public abstract ResenaDao resenaDao();//te entrega el DAO de reseña

    private static AppDatabase instancia; //guarda la base de datos ya abierta

    public static synchronized AppDatabase getInstance(Context context) {
        if (instancia == null) { //si es nula se crea la base de datos
            instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "cine_db")
                    .fallbackToDestructiveMigration(true)
                    .build();
        }
        return instancia; //sino se devuelve la base de datos ya abierta
    }
}