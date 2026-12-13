package com.example.clapster.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clapster.R;
import com.example.clapster.data.entity.Pelicula;

import java.util.List;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clapster.R;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.db.DatosPrueba;
import com.example.clapster.data.entity.Pelicula;

import java.util.List;
import java.util.concurrent.Executors;

public class CatalogoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogo);
        //buscamos cada botón y definimos donde debe ir
        findViewById(R.id.navAnadir).setOnClickListener(v ->
                startActivity(new Intent(this, BuscarActivity.class)));
        findViewById(R.id.navPerfil).setOnClickListener(v ->
                startActivity(new Intent(this, PerfilActivity.class)));
        findViewById(R.id.navBuscar).setOnClickListener(v ->
                startActivity(new Intent(this, BuscarActivity.class)));
        findViewById(R.id.navCatalogo).setOnClickListener(v ->
                Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show());
        findViewById(R.id.navActividad).setOnClickListener(v ->
                Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show());
        //Recycler sirve para listas largas
        RecyclerView rv = findViewById(R.id.rvPeliculas);
        rv.setLayoutManager(new GridLayoutManager(this, 3)); //va de 3 en 3
        Executors.newSingleThreadExecutor().execute(() -> { //llamamos a un hilo
            AppDatabase db = AppDatabase.getInstance(this); //llamamos a la base de datos
            DatosPrueba.cargarSiVacia(db);
            List<Pelicula> peliculas = db.peliculaDao().obtenerTodas(); //muestra todas las peli

            //ejecutamos en el hilo principal
            runOnUiThread(() -> rv.setAdapter(new PeliculaAdapter(peliculas, p -> { //adapter para mostrar las películas
                Intent intent = new Intent(this, FichaActivity.class); //intent para ir a la ficha
                intent.putExtra("peliculaId", p.id); //pasamos el id
                startActivity(intent); //se inicia
            })));
        });
    }
    }
