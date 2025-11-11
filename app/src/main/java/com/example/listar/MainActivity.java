package com.example.listar;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNombreRol, edtDescripcionRol;
    Button btnGuardarRol;
    ListView lvRoles;
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRoles;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNombreRol = findViewById(R.id.edtNombreRol);
        edtDescripcionRol = findViewById(R.id.edtDescripcionRol);
        btnGuardarRol = findViewById(R.id.btnGuardarRol);
        lvRoles = findViewById(R.id.lvRoles);

        db = new DBHelper(this);

        cargarRoles();

        btnGuardarRol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombreRol.getText().toString().trim();
                String descripcion = edtDescripcionRol.getText().toString().trim();

                if(nombre.isEmpty()){
                    Toast.makeText(MainActivity.this, "El nombre del rol no puede estar vacío", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean exito = db.insertarRol(nombre, descripcion);

                if(exito){
                    Toast.makeText(MainActivity.this, "Rol insertado correctamente", Toast.LENGTH_SHORT).show();
                    edtNombreRol.setText("");
                    edtDescripcionRol.setText("");
                    cargarRoles();
                } else {
                    Toast.makeText(MainActivity.this, "Error al insertar el rol", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();

        if (listaRoles != null) {
            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1,
                    listaRoles);
            lvRoles.setAdapter(adapter);
        } else {
            listaRoles = new ArrayList<>();
            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1,
                    listaRoles);
            lvRoles.setAdapter(adapter);
            Toast.makeText(this, "No se pudieron cargar los roles de la base de datos.", Toast.LENGTH_LONG).show();
        }
    }
}