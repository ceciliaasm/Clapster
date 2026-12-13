package com.example.clapster.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.clapster.R;
import com.example.clapster.util.Sesion;

public class InicioActivity extends AppCompatActivity {
    // es el primer activity que se abre al iniciar la app

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (Sesion.haySesion(this)) { //si hay sesión
            startActivity(new Intent(this, CatalogoActivity.class));
            finish();
            return;
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnIrLogin = findViewById(R.id.btnIrLogin); //definimos los botones
        Button btnIrRegistro = findViewById(R.id.btnIrRegistro);
//dependiendo de cual se puse lleva al login o al registro
        btnIrLogin.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
        btnIrRegistro.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroActivity.class)));
    }
}