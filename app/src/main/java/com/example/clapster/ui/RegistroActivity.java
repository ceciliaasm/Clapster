package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.clapster.R;
import com.example.clapster.data.dao.UsuarioDao;
import com.example.clapster.data.db.AppDatabase;
import com.example.clapster.data.entity.Usuario;
import com.example.clapster.util.Seguridad;
import java.util.concurrent.Executors;
import com.example.clapster.util.Sesion;

public class RegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
//definimos lo del xml
        EditText etUsuario = findViewById(R.id.etUsuario);
        EditText etCorreo = findViewById(R.id.etCorreo);
        EditText etContrasena = findViewById(R.id.etContrasena);
        EditText etRepiteContrasena = findViewById(R.id.etRepiteContrasena);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> { //botón de registrar
            String usuario = etUsuario.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String contrasena = etContrasena.getText().toString();
            String repite = etRepiteContrasena.getText().toString();

            //si algún campo está vacío
            if (usuario.isEmpty() || correo.isEmpty() || contrasena.isEmpty()) {
                mostrar("Rellena todos los campos");
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                mostrar("El correo no es válido");
                return;
            }
            //contraseña de menos de 6 caracteres
            if (contrasena.length() < 6) {
                mostrar("La contraseña debe tener al menos 6 caracteres");
                return;
            }
            if (!contrasena.equals(repite)) {
                mostrar("Las contraseñas no coinciden");
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> { //hilo
                UsuarioDao dao = AppDatabase.getInstance(this).usuarioDao(); //buscamos el usuario

                if (dao.buscarPorNombre(usuario) != null) {
                    runOnUiThread(() -> mostrar("Ese nombre de usuario ya existe")); //si ya existe se avisa
                    return;
                }
                //si ya se ha registrado con ese correo
                if (dao.buscarPorCorreo(correo) != null) {
                    runOnUiThread(() -> mostrar("Ese correo ya está registrado"));
                    return;
                }
                //se crea el nuevo usuario
                Usuario u = new Usuario();
                u.nombreUsuario = usuario;
                u.correo = correo;
                u.contrasena = Seguridad.cifrar(contrasena);
                u.usuarioFp = "";
                u.bio = "";
                u.web = "";
                long id = dao.insertar(u);              // devuelve el id del usuario nuevo
                Sesion.iniciar(this, (int) id);         // guardamos quién ha entrado

                runOnUiThread(() -> {
                    mostrar("Cuenta creada");
                    Intent intent = new Intent(this, CatalogoActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                });      // cierra el runOnUiThread
            });          // cierra el hilo
        });              // cierra el click del botón
    }                    // cierra onCreate

    private void mostrar(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

}