package com.example.ap_listar;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtDescripcion;
    Button btnGuardar;
    DbHelper db;
    RecyclerView rvRoles;
    RolAdapter adapter;
    ArrayList<Rol> listaRoles;
    Rol rolEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.etNombre);
        txtDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnAgregarRol);
        rvRoles = findViewById(R.id.rvRoles);

        db = new DbHelper(this);
        
        rvRoles.setLayoutManager(new LinearLayoutManager(this));
        cargarRoles();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = txtNombre.getText().toString().trim();
                String descripcion = txtDescripcion.getText().toString().trim();

                if (nombre.isEmpty()){
                    Toast.makeText(MainActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (rolEditando != null) {
                    // Modo edición
                    rolEditando.setNombre(nombre);
                    rolEditando.setDescripcion(descripcion);
                    db.ActualizarRol(rolEditando);
                    Toast.makeText(MainActivity.this, "Rol actualizado", Toast.LENGTH_SHORT).show();
                    rolEditando = null;
                    btnGuardar.setText("Agregar Rol");
                } else {
                    // Modo inserción
                    boolean exito = db.insertarRol(nombre, descripcion);
                    if (exito){
                        Toast.makeText(MainActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                    }
                }

                txtNombre.setText("");
                txtDescripcion.setText("");
                cargarRoles();
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new RolAdapter(listaRoles, new RolAdapter.OnItemClickListener() {
            @Override
            public void onEditarClick(Rol rol) {
                rolEditando = rol;
                txtNombre.setText(rol.getNombre());
                txtDescripcion.setText(rol.getDescripcion());
                btnGuardar.setText("Actualizar Rol");
                // Actualizar en la base de datos cuando se presiona editar
                db.ActualizarRol(rol);
            }

            @Override
            public void onEliminarClick(Rol rol) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Confirmar eliminación")
                        .setMessage("¿Estás seguro de eliminar el rol " + rol.getNombre() + "?")
                        .setPositiveButton("Eliminar", (dialog, which) -> {
                            db.EliminarRol(rol.getId());
                            Toast.makeText(MainActivity.this, "Rol eliminado", Toast.LENGTH_SHORT).show();
                            cargarRoles();
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        });
        rvRoles.setAdapter(adapter);
    }
}


