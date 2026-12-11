package com.example.clapster.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.R;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;

import java.util.List;
import java.util.concurrent.Executors;

public class FichaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ficha);

        int peliculaId = getIntent().getIntExtra("peliculaId", -1);

        ImageView ivPortada = findViewById(R.id.ivPortadaFicha);
        TextView tvTitulo = findViewById(R.id.tvTituloFicha);
        TextView tvDatos = findViewById(R.id.tvDatosFicha);
        TextView tvGeneros = findViewById(R.id.tvGenerosFicha);
        TextView tvSinopsis = findViewById(R.id.tvSinopsisFicha);

        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            Pelicula p = db.peliculaDao().obtenerPorId(peliculaId);
            if (p == null) {
                runOnUiThread(this::finish);
                return;
            }

            List<Genero> generos = db.peliculaGeneroDao().generosDePelicula(p.id);
            StringBuilder textoGeneros = new StringBuilder();
            for (Genero g : generos) {
                if (textoGeneros.length() > 0) textoGeneros.append(" · ");
                textoGeneros.append(g.nombre);
            }

            String anio = (p.fechaEstreno != null && p.fechaEstreno.length() >= 4)
                    ? p.fechaEstreno.substring(0, 4) : "";
            int idImagen = (p.portada != null)
                    ? getResources().getIdentifier(p.portada, "drawable", getPackageName())
                    : 0;

            runOnUiThread(() -> {
                tvTitulo.setText(p.titulo);
                tvDatos.setText(anio + " · " + p.duracion + " min · " + p.director);
                tvGeneros.setText(textoGeneros.toString());
                tvSinopsis.setText(p.sinopsis);
                if (idImagen != 0) ivPortada.setImageResource(idImagen);
            });
        });
    }
}