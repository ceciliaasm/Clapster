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
        findViewById(R.id.navAnadir).setOnClickListener(v ->
                startActivity(new Intent(this, BuscarActivity.class)));
        RecyclerView rv = findViewById(R.id.rvPeliculas);
        rv.setLayoutManager(new GridLayoutManager(this, 3));

        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            DatosPrueba.cargarSiVacia(db);
            List<Pelicula> peliculas = db.peliculaDao().obtenerTodas();

            runOnUiThread(() -> rv.setAdapter(new PeliculaAdapter(peliculas, p -> {
                Intent intent = new Intent(this, FichaActivity.class);
                intent.putExtra("peliculaId", p.id);
                startActivity(intent);
            })));
        });
    }
    }
