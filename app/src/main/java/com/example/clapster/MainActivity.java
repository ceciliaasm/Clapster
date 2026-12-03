package com.example.clapster;


import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvPeliculas = findViewById(R.id.tvPeliculas);
        ExecutorService ejecutor = Executors.newSingleThreadExecutor(); //se crea un hilo

        ejecutor.execute(() -> {
            AppDatabase db = AppDatabase.getInstance(this);

            if (db.peliculaDao().contar() == 0) { //sino hay peliculas en la base de datos
                List<Pelicula> lista = new ArrayList<>();
                lista.add(crear("Parásitos",
                        "Una familia humilde se infiltra poco a poco en la vida de una familia rica.",
                        132, "2019-05-30", "Bong Joon-ho"));
                lista.add(crear("Blade Runner",
                        "Un cazador de androides persigue a unos replicantes fugados en una ciudad futurista.",
                        117, "1982-06-25", "Ridley Scott"));
                lista.add(crear("Amélie",
                        "Una joven parisina decide mejorar en secreto la vida de quienes la rodean.",
                        122, "2001-04-25", "Jean-Pierre Jeunet"));
                db.peliculaDao().insertarTodas(lista);
            }

            List<Pelicula> todas = db.peliculaDao().obtenerTodas();
            StringBuilder texto = new StringBuilder();
            for (Pelicula p : todas) {
                texto.append(p.titulo)
                        .append(" (").append(p.fechaEstreno).append(")\n");
            }

            runOnUiThread(() -> tvPeliculas.setText(texto.toString()));
        });
    }

    private Pelicula crear(String titulo, String sinopsis, int duracion,
                           String fechaEstreno, String director) { //crear pelicula
        Pelicula p = new Pelicula();
        p.titulo = titulo;
        p.sinopsis = sinopsis;
        p.portada = "";
        p.duracion = duracion;
        p.fechaEstreno = fechaEstreno;
        p.director = director;
        return p;
    }
}