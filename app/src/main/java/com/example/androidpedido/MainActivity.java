package com.example.androidpedido;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtBienvenida, txtTitulo;
    private ProgressBar progressBar;
    private ListView listViewProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste para modo EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Vincular vistas del XML
        txtBienvenida = findViewById(R.id.txtBienvenida);
        txtTitulo = findViewById(R.id.txtTitulo);
        progressBar = findViewById(R.id.progressBar);
        listViewProductos = findViewById(R.id.listViewProductos);

        // Recuperar datos del intent (enviados desde LoginActivity)
        String nombre = getIntent().getStringExtra("nombre");
        String rol = getIntent().getStringExtra("rol");

        if (nombre != null && !nombre.isEmpty()) {
            txtBienvenida.setText("Bienvenido, " + nombre);
        } else {
            txtBienvenida.setText("Bienvenido");
        }

        if (rol != null) {
            txtTitulo.setText("Lista de Productos (" + rol + ")");
        }
    }
}
