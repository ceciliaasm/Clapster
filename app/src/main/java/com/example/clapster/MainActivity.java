package com.example.clapster;

//imports  de las clases
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.db.DatosPrueba;
import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.ui.InicioActivity;
import com.example.clapster.ui.RegistroActivity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvPeliculas = findViewById(R.id.tvPeliculas);
        ExecutorService ejecutor = Executors.newSingleThreadExecutor(); //ejecutor de hilos

        ejecutor.execute(() -> { //le pedimos que ejecute esto
            AppDatabase db = AppDatabase.getInstance(this); //nos conectamos a la base de datos y comprobamos si ya está creada
            DatosPrueba.cargarSiVacia(db); //si está vacía la cargamos con datos de prueba

            List<Pelicula> todas = db.peliculaDao().obtenerTodas(); //obtenemos todas las películas
            StringBuilder texto = new StringBuilder(); //creamos un string builder para que nos muestre las peliculas
            for (Pelicula p : todas) { //por cada pelicula en todas
                texto.append(p.titulo) //mostramos los datos
                        .append(" (").append(p.fechaEstreno).append(")\n");
                for (Genero g : db.peliculaGeneroDao().generosDePelicula(p.id)) { //por cada genero
                    texto.append("   · ").append(g.nombre).append("\n");
                }
            }

            runOnUiThread(() -> tvPeliculas.setText(texto.toString())); //se ejecuta en hilo principal
        });
        startActivity(new Intent(this, InicioActivity.class)); //hay que cambiar unas cosas asi q por ahora se empieza asi
    }
}