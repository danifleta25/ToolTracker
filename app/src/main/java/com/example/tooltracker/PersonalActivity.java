package com.example.tooltracker;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tooltracker.db.GestionDB;
import com.example.tooltracker.model.Empleado;

import java.util.List;

public class PersonalActivity extends AppCompatActivity {

    private EditText etDni;
    private EditText etNombre;
    private EditText etApellidos;
    private EditText etUsuario;
    private EditText etPassword;
    private Spinner spRol;
    private ListView lvEmpleados;
    private GestionDB db;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal);

        db = new GestionDB(this);

        etDni = findViewById(R.id.etDni);
        etNombre = findViewById(R.id.etNombreEmp);
        etApellidos = findViewById(R.id.etApellidosEmp);
        spRol = findViewById(R.id.spRol);
        etUsuario = findViewById(R.id.etUsuarioEmp);
        etPassword = findViewById(R.id.etPasswordEmp);
        lvEmpleados = findViewById(R.id.lvEmpleados);
        Button btnGuardar = findViewById(R.id.btnGuardarEmpleado);

        String[] roles = {"Encargado", "Jefe de Equipo", "Operario"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, roles
        );
        spRol.setAdapter(adapter);

        // Mostrar u ocultar campos de user y pass según rol
        spRol.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                boolean esOperario = "Operario".equals(roles[position]);
                int visibilidad = esOperario ? View.GONE : View.VISIBLE;
                etUsuario.setVisibility(visibilidad);
                etPassword.setVisibility(visibilidad);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        btnGuardar.setOnClickListener(v -> guardarEmpleado());
        cargarLista();

    }


    private void guardarEmpleado(){
        String dni = etDni.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String apellidos = etApellidos.getText().toString().trim();
        String rol = spRol.getSelectedItem().toString();

        //Comprobar campos vacios
        if (dni.isEmpty() || nombre.isEmpty() || apellidos.isEmpty()){
            Toast.makeText(this, "Rellena DNI, nombre y apellidos", Toast.LENGTH_SHORT).show();
        }

        Empleado emp;
        if ("Operario".equalsIgnoreCase(rol)) {
            emp = new Empleado(dni, nombre, apellidos, rol);
        } else {
            String usuario = etUsuario.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            if (usuario.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Rellena usuario y contraseña", Toast.LENGTH_SHORT).show();
                return;
            }
            emp = new Empleado(dni, nombre, apellidos, rol, usuario, password);
        }

        if(db.guardarEmpleado(emp)) {
            Toast.makeText(this, "Empleado guardado con éxito", Toast.LENGTH_SHORT).show();
            etDni.setText("");
            etNombre.setText("");
            etApellidos.setText("");
            etUsuario.setText("");
            etPassword.setText("");
            cargarLista();
        } else {
            Toast.makeText(this, "Error al guardar empleado", Toast.LENGTH_SHORT).show();
        }
    }


    private void cargarLista() {
        List<Empleado> lista = db.obtenerEmpleados();
        ArrayAdapter<Empleado> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, lista
        );
        lvEmpleados.setAdapter(adapter);
    }








}