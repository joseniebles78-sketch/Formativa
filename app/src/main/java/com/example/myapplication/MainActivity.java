package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnGuardar;
    EditText nombre, edad;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinnerOpciones);
        btnGuardar = findViewById(R.id.btnGuardar);
        nombre = findViewById(R.id.nombre);
        edad = findViewById(R.id.edad);

        prefs = getSharedPreferences("MisPreferencias", MODE_PRIVATE);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.opciones_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        nombre.setText(prefs.getString("nombre", ""));
        edad.setText(prefs.getString("edad", ""));

        String opcionGuardada = prefs.getString("categoria", null);
        if (opcionGuardada != null) {
            int pos = adapter.getPosition(opcionGuardada);
            spinner.setSelection(pos);
        }

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nom = nombre.getText().toString().trim();
                String ed = edad.getText().toString().trim();
                String opcion = spinner.getSelectedItem().toString();

                if (TextUtils.isEmpty(nom) || TextUtils.isEmpty(ed)) {
                    Toast.makeText(MainActivity.this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("nombre", nom);
                editor.putString("edad", ed);
                editor.putString("categoria", opcion);
                editor.apply();

                String categoria = prefs.getString("categoria", "");

                Intent intent;

                switch (categoria) {
                    case "Deportes":
                        intent = new Intent(MainActivity.this, DeportesActivity.class);
                        break;

                    case "Música":
                        intent = new Intent(MainActivity.this, MusicaActivity.class);
                        break;

                    case "Cine":
                        intent = new Intent(MainActivity.this, CineActivity.class);
                        break;

                    default:
                        Toast.makeText(MainActivity.this, "Categoría no válida", Toast.LENGTH_SHORT).show();
                        return;
                }

                startActivity(intent);
            }
        });
    }
}