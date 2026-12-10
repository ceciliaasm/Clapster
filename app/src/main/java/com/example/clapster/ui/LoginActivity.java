package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clapster.MainActivity;
import com.example.clapster.R;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Usuario;
import com.example.clapster.util.Seguridad;
import com.example.clapster.util.Sesion;

import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsuario = findViewById(R.id.etUsuario);
        EditText etContrasena = findViewById(R.id.etContrasena);
        Button btnEntrar = findViewById(R.id.btnEntrar);

        btnEntrar.setOnClickListener(v -> {
            String usuario = etUsuario.getText().toString().trim();
            String contrasena = etContrasena.getText().toString();

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                mostrar("Rellena todos los campos");
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                Usuario u = AppDatabase.getInstance(this)
                        .usuarioDao().buscarPorNombre(usuario);

                if (u == null || !Seguridad.coincide(contrasena, u.contrasena)) {
                    runOnUiThread(() -> mostrar("Usuario o contraseña incorrectos"));
                    return;
                }

                Sesion.iniciar(this, u.id);

                runOnUiThread(() -> {
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                });
            });
        });
    }

    private void mostrar(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}