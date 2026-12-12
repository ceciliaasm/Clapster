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

        findViewById(R.id.btnAtrasBuscar).setOnClickListener(v -> finish());

        EditText etBuscar = findViewById(R.id.etBuscar);
        RecyclerView rv = findViewById(R.id.rvResultados);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ResultadoAdapter(new ArrayList<>(), p -> {
            Intent intent = new Intent(this, FichaActivity.class);
            intent.putExtra("peliculaId", p.id);
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                cargar(s.toString().trim());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        cargar("");
    }

    private void cargar(String texto) {
        ejecutor.execute(() -> {
            PeliculaDao dao = AppDatabase.getInstance(this).peliculaDao();
            List<Pelicula> lista = texto.isEmpty() ? dao.obtenerTodas() : dao.buscar(texto);
            runOnUiThread(() -> adapter.actualizar(lista));
        });
    }
}