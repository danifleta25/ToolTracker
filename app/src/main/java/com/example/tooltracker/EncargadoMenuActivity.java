package com.example.tooltracker;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class EncargadoMenuActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_encargado_menu);

        TextView tvBienvenida = findViewById(R.id.tvBienvenidaAdmin);
        Button btnInventario = findViewById(R.id.btnInventario);
        Button btnPersonal = findViewById(R.id.btnPersonal);
        Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        String nombre = getIntent().getStringExtra("NOMBRE_EMPLEADO");
        if (nombre != null && !nombre.isEmpty()) {
            tvBienvenida.setText("Hola, " + nombre);
        }

        btnInventario.setOnClickListener(v ->
            startActivity(new Intent(this, InventarioActivity.class)));

        btnPersonal.setOnClickListener(v ->
                startActivity(new Intent(this, PersonalActivity.class)));

        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

    }
}