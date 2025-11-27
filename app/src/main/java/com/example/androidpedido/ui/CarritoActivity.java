package com.example.androidpedido.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidpedido.R;
import com.example.androidpedido.adapters.CarritoAdapter;
import com.example.androidpedido.api.ApiClient;
import com.example.androidpedido.api.PedidoService;
import com.example.androidpedido.model.DetallePedido;
import com.example.androidpedido.util.SessionManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CarritoActivity extends AppCompatActivity {

    private RecyclerView recyclerCarrito;
    private Button btnConfirmarPedido;
    private List<DetallePedido> carrito;
    private PedidoService pedidoService;
    private SessionManager sessionManager;
    private CarritoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        recyclerCarrito = findViewById(R.id.recyclerCarrito);
        btnConfirmarPedido = findViewById(R.id.btnConfirmarPedido);
        recyclerCarrito.setLayoutManager(new LinearLayoutManager(this));

        sessionManager = new SessionManager(this);
        pedidoService = ApiClient.getClient(sessionManager).create(PedidoService.class);

        // 🔹 Recuperar el carrito desde ClienteActivity
        carrito = (List<DetallePedido>) getIntent().getSerializableExtra("carrito");
        if (carrito == null) carrito = new ArrayList<>();

        // 🔹 Configurar adaptador del RecyclerView
        adapter = new CarritoAdapter(carrito, this, detalle -> {
            carrito.remove(detalle);
            adapter.notifyDataSetChanged();
        });
        recyclerCarrito.setAdapter(adapter);

        // 🔹 Confirmar pedido
        btnConfirmarPedido.setOnClickListener(v -> confirmarPedido());
    }

    private void confirmarPedido() {
        Long usuarioId = sessionManager.getUserId();

        if (usuarioId == null) {
            Toast.makeText(this, "Usuario no identificado", Toast.LENGTH_SHORT).show();
            return;
        }

        if (carrito.isEmpty()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🔹 Enviar pedido al backend
        pedidoService.crearPedido(usuarioId, carrito).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(CarritoActivity.this, "Pedido enviado correctamente", Toast.LENGTH_SHORT).show();
                    carrito.clear();
                    adapter.notifyDataSetChanged();
                    finish();
                } else {
                    Toast.makeText(CarritoActivity.this, "Error al enviar pedido", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                Toast.makeText(CarritoActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
