package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.R;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Usuario;
import com.example.clapster.util.Sesion;

import java.util.Locale;
import java.util.concurrent.Executors;

public class PerfilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        findViewById(R.id.btnAtrasPerfil).setOnClickListener(v -> finish()); //ir hacia atras
//definimos variables del xml
        TextView tvNombre = findViewById(R.id.tvNombrePerfil);
        TextView tvValoradas = findViewById(R.id.tvValoradas);
        TextView tvMedia = findViewById(R.id.tvMedia);
        Button btnCerrar = findViewById(R.id.btnCerrarSesion);
//el id debe ser el de la sesion actual
        int usuarioId = Sesion.usuarioActual(this);
//en otro hilo
        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            Usuario u = db.usuarioDao().obtenerPorId(usuarioId); //buscamos el usuario
            int total = db.resenaDao().contarDeUsuario(usuarioId); //contamos las reseñas
            float media = db.resenaDao().notaMedia(usuarioId); //calculamos la media

            runOnUiThread(() -> { //hilo principal
                tvNombre.setText(u != null ? u.nombreUsuario : "Usuario"); //se muestra el usuario
                tvValoradas.setText(String.valueOf(total)); //se muestra el numero de valoradas
                tvMedia.setText(total == 0
                        ? "–"
                        : String.format(Locale.getDefault(), "%.1f", media));
            });
        });

        btnCerrar.setOnClickListener(v -> { //si se cierra sesión
            Sesion.cerrar(this);
            Intent intent = new Intent(this, InicioActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}