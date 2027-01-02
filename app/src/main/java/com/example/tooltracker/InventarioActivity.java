package com.example.tooltracker;

import android.os.Bundle;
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
import com.example.tooltracker.model.Herramienta;

import java.util.List;

public class InventarioActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etCategoria;
    private EditText etStockTotal;
    private Spinner spEstado;
    private ListView lvHerramientas;
    private GestionDB db;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventario);

        db = new GestionDB(this);

        etNombre = findViewById(R.id.etNombreHerramienta);
        etCategoria = findViewById(R.id.etCategoria);
        etStockTotal = findViewById(R.id.etStockTotal);
        spEstado = findViewById(R.id.spEstadoHerramienta);
        lvHerramientas = findViewById(R.id.lvHerramientas);
        Button btnGuardar = findViewById(R.id.btnGuardarHerramienta);

        String[] estados = {"Operativa", "En reparacion", "Baja"};
        ArrayAdapter<String> estadoAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, estados
        );
        spEstado.setAdapter(estadoAdapter);

        btnGuardar.setOnClickListener(v -> guardarHerramienta());
        cargarLista();
    }

    private void guardarHerramienta() {
        String nombre = etNombre.getText().toString().trim();
        String categoria = etCategoria.getText().toString().trim();
        String stockTotal = etStockTotal.getText().toString().trim();
        String estado = spEstado.getSelectedItem().toString();

        // Comprobar que los campos están rellenos
        if (nombre.isEmpty() || categoria.isEmpty() || stockTotal.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int stock = Integer.parseInt(stockTotal);
        if (stock <= 0) {
            Toast.makeText(this, "El estock no puede ser 0 o negativo", Toast.LENGTH_SHORT).show();
            return;
        }

        Herramienta h = new Herramienta(nombre, categoria, stock, stock, estado);
        if(db.guardarHerramienta(h)) {
            Toast.makeText(this, "Herramienta guardada", Toast.LENGTH_SHORT).show();
            etCategoria.setText("");
            etStockTotal.setText("");
            cargarLista();
        } else {
            Toast.makeText(this, "Error al guardar la herramienta", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarLista() {
        List<Herramienta> lista = db.obtenerHerramientas();
        ArrayAdapter<Herramienta> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, lista
        );
        lvHerramientas.setAdapter(adapter);
    }

}