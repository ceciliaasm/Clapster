package com.example.clapster.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.R;
import com.example.clapster.data.dao.ResenaDao;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Genero;
import com.example.clapster.data.entity.Pelicula;
import com.example.clapster.data.entity.Resena;
import com.example.clapster.util.Sesion;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class FichaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ficha);

        int peliculaId = getIntent().getIntExtra("peliculaId", -1);
        int usuarioId = Sesion.usuarioActual(this);

        ImageView ivPortada = findViewById(R.id.ivPortadaFicha);
        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());
        TextView tvTitulo = findViewById(R.id.tvTituloFicha);
        TextView tvDatos = findViewById(R.id.tvDatosFicha);
        TextView tvGeneros = findViewById(R.id.tvGenerosFicha);
        TextView tvSinopsis = findViewById(R.id.tvSinopsisFicha);
        RatingBar rbValoracion = findViewById(R.id.rbValoracion);
        Button btnGuardar = findViewById(R.id.btnGuardarValoracion);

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

            Resena existente = db.resenaDao().buscar(usuarioId, p.id);

            runOnUiThread(() -> {
                tvTitulo.setText(p.titulo);
                tvDatos.setText(anio + " · " + p.duracion + " min · " + p.director);
                tvGeneros.setText(textoGeneros.toString());
                tvSinopsis.setText(p.sinopsis);
                if (idImagen != 0) ivPortada.setImageResource(idImagen);
                if (existente != null) rbValoracion.setRating(existente.estrellas);
            });
        });

        btnGuardar.setOnClickListener(v -> {
            float estrellas = rbValoracion.getRating();
            if (estrellas == 0) {
                Toast.makeText(this, "Elige una puntuación", Toast.LENGTH_SHORT).show();
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                ResenaDao dao = AppDatabase.getInstance(this).resenaDao();
                Resena r = dao.buscar(usuarioId, peliculaId);

                if (r == null) {
                    r = new Resena();
                    r.usuarioId = usuarioId;
                    r.peliculaId = peliculaId;
                    r.estrellas = estrellas;
                    r.texto = "";
                    r.fechaVista = new SimpleDateFormat("yyyy-MM-dd", Locale.US)
                            .format(new Date());
                    dao.insertar(r);
                } else {
                    r.estrellas = estrellas;
                    dao.actualizar(r);
                }

                runOnUiThread(() -> Toast.makeText(this,
                        "Valoración guardada", Toast.LENGTH_SHORT).show());
            });
        });
    }
}