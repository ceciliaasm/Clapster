package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clapster.R;
import com.example.clapster.data.dao.PeliculaDao;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BuscarActivity extends AppCompatActivity {

    private final ExecutorService ejecutor = Executors.newSingleThreadExecutor();
    private ResultadoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar);
//si se da al boton de atras se vuelve a la pantalla anterior
        findViewById(R.id.btnAtrasBuscar).setOnClickListener(v -> finish());

        EditText etBuscar = findViewById(R.id.etBuscar); //que se busca
        RecyclerView rv = findViewById(R.id.rvResultados); //resultados de la busqueda
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ResultadoAdapter(new ArrayList<>(), p -> { //se selecciona una pelicula
            Intent intent = new Intent(this, FichaActivity.class);
            intent.putExtra("peliculaId", p.id);
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        etBuscar.addTextChangedListener(new TextWatcher() { //mira el texto en tiempo real
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { //cuando cambia el texto se actualiza
                cargar(s.toString().trim());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        cargar(""); //inicialmente cargan todas las peliculas
    }

    private void cargar(String texto) {
        ejecutor.execute(() -> { //hilo
            PeliculaDao dao = AppDatabase.getInstance(this).peliculaDao(); //busca peliculas
            List<Pelicula> lista = texto.isEmpty() ? dao.obtenerTodas() : dao.buscar(texto); //sino se busca se muestra todo_
            runOnUiThread(() -> adapter.actualizar(lista)); //se actualiza la lista en el hilo principal
        });
    }
}