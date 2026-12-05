package com.example.clapster.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.clapster.data.dao.GeneroDao;
import com.example.clapster.data.dao.PeliculaDao;
import com.example.clapster.data.dao.PeliculaGeneroDao;
import com.example.clapster.data.dao.ResenaDao;
import com.example.clapster.data.dao.UsuarioDao;
import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.data.entity.PeliculaGenero;
import com.example.clapster.data.entity.Resena;
import com.example.clapster.data.entity.Usuario;


@Database(entities = {Pelicula.class, Usuario.class, Resena.class,
        Genero.class, PeliculaGenero.class},
        version = 6, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PeliculaDao peliculaDao();
    public abstract ResenaDao resenaDao();
    public abstract GeneroDao generoDao();
    public abstract UsuarioDao usuarioDao();
    public abstract PeliculaGeneroDao peliculaGeneroDao();
    private static AppDatabase instancia;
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