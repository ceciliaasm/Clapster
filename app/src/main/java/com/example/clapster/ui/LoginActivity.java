package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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

        EditText etUsuario = findViewById(R.id.etUsuario); //definimos los campos
        EditText etContrasena = findViewById(R.id.etContrasena);
        Button btnEntrar = findViewById(R.id.btnEntrar);

        btnEntrar.setOnClickListener(v -> { //cuando se de a entrar
            String usuario = etUsuario.getText().toString().trim(); //pilla usuario y contraseña
            String contrasena = etContrasena.getText().toString();

            if (usuario.isEmpty() || contrasena.isEmpty()) { //si alguno esta vacío
                mostrar("Rellena todos los campos");
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> { //le pedimos a un hilo
                Usuario u = AppDatabase.getInstance(this) //buscar al usuario
                        .usuarioDao().buscarPorNombre(usuario);

                if (u == null || !Seguridad.coincide(contrasena, u.contrasena)) { //sino coincide la contraseña o el usuario
                    runOnUiThread(() -> mostrar("Usuario o contraseña incorrectos"));
                    return;
                }

                Sesion.iniciar(this, u.id); //inicia sesión

                runOnUiThread(() -> { //hilo principal
                    Intent intent = new Intent(this, CatalogoActivity.class); //abre el catalogo
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                });
            });
        });
    }

    private void mostrar(String mensaje) { //se muestra creado
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}