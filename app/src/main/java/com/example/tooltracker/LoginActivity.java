package com.example.tooltracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tooltracker.db.GestionDB;
import com.example.tooltracker.model.Empleado;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsuario;
    private EditText etPassword;
    private Button btnLogin;
    private GestionDB db;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new GestionDB(this);

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> iniciarSesion());
    }

    private void iniciarSesion() {
        String user = etUsuario.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Introduce usuario y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        Empleado emp = db.comprobarLogin(user, pass);

        if (emp == null || !emp.tieneAccesoLogin()) {
            Toast.makeText(this, "Credenciales incorrectas o sin acceso", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent;
        if ("Encargado".equalsIgnoreCase(emp.getRol())){
            intent = new Intent(this, EncargadoMenuActivity.class);
        } else {
            intent = new Intent(this, JefeMenuActivity.class);
        }

        intent.putExtra("ID_EMPLEADO", emp.getIdEmpleado());
        intent.putExtra("NOMBRE_EMPLEADO", emp.getNombre());
        intent.putExtra("ROL_EMPLEADO", emp.getRol());

        startActivity(intent);
        finish(); // Evita volver al login pulsando "Atrás"



    }
}