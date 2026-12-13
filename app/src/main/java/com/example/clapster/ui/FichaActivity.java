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

        int peliculaId = getIntent().getIntExtra("peliculaId", -1); //pasamos el id
        int usuarioId = Sesion.usuarioActual(this); //pasamos el usuario
//todo_ esto son los campos que tiene la ficha, se definen en el xml y se pasan aqui
        ImageView ivPortada = findViewById(R.id.ivPortadaFicha);
        findViewById(R.id.btnAtras).setOnClickListener(v -> finish());
        TextView tvTitulo = findViewById(R.id.tvTituloFicha);
        TextView tvDatos = findViewById(R.id.tvDatosFicha);
        TextView tvGeneros = findViewById(R.id.tvGenerosFicha);
        TextView tvSinopsis = findViewById(R.id.tvSinopsisFicha);
        RatingBar rbValoracion = findViewById(R.id.rbValoracion);
        Button btnGuardar = findViewById(R.id.btnGuardarValoracion);

        Executors.newSingleThreadExecutor().execute(() -> { //en un hilo
            AppDatabase db = AppDatabase.getInstance(this); //llamamos a la base de datos
            Pelicula p = db.peliculaDao().obtenerPorId(peliculaId); //llamamos a la base de datos de pelis y pedimos una con ese id
            if (p == null) { //si es nula no la muestra
                runOnUiThread(this::finish);
                return;
            }

            List<Genero> generos = db.peliculaGeneroDao().generosDePelicula(p.id); //generos de la pelicula
            StringBuilder textoGeneros = new StringBuilder();
            for (Genero g : generos) { //esto sirve para mostrar el/los genero/s de la peli
                if (textoGeneros.length() > 0) textoGeneros.append(" · ");
                textoGeneros.append(g.nombre);
            }

            String anio = (p.fechaEstreno != null && p.fechaEstreno.length() >= 4) //si tiene año muestra
                    ? p.fechaEstreno.substring(0, 4) : "";
            int idImagen = (p.portada != null) //si tiene portada muestra
                    ? getResources().getIdentifier(p.portada, "drawable", getPackageName())
                    : 0;

            Resena existente = db.resenaDao().buscar(usuarioId, p.id); //si existe valoracion la muestra

            runOnUiThread(() -> { //en hilo principal se muestra todo_
                tvTitulo.setText(p.titulo);
                tvDatos.setText(anio + " · " + p.duracion + " min · " + p.director);
                tvGeneros.setText(textoGeneros.toString());
                tvSinopsis.setText(p.sinopsis);
                if (idImagen != 0) ivPortada.setImageResource(idImagen);
                if (existente != null) rbValoracion.setRating(existente.estrellas);
            });
        });

        btnGuardar.setOnClickListener(v -> { //guarda la valoración
            float estrellas = rbValoracion.getRating();
            if (estrellas == 0) { //sino hay estrellas no se puede guardar
                Toast.makeText(this, "Elige una puntuación", Toast.LENGTH_SHORT).show();
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> { //en un hilo
                ResenaDao dao = AppDatabase.getInstance(this).resenaDao(); //busca las reseñas de la base de datos
                Resena r = dao.buscar(usuarioId, peliculaId);

                if (r == null) { //sino hay reseña la crea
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
                        "Valoración guardada", Toast.LENGTH_SHORT).show()); //se muestra que se ha guardado
            });
        });
    }
}