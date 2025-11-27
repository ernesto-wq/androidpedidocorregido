package com.example.androidpedido.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidpedido.R;
import com.example.androidpedido.adapters.ProductoAdapter;
import com.example.androidpedido.api.ApiClient;
import com.example.androidpedido.api.PedidoService;
import com.example.androidpedido.api.ProductoService;
import com.example.androidpedido.model.DetallePedido;
import com.example.androidpedido.model.Producto;
import com.example.androidpedido.util.SessionManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClienteActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private ProductoService productoService;
    private PedidoService pedidoService;
    private SessionManager sessionManager;
    private Button btnVerPedido;
    private List<DetallePedido> carrito = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente);

        recycler = findViewById(R.id.recyclerProductosCliente);
        btnVerPedido = findViewById(R.id.btnVerPedido);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        // Inicializar session y servicios
        sessionManager = new SessionManager(this);
        productoService = ApiClient.getClient(sessionManager).create(ProductoService.class);
        pedidoService = ApiClient.getClient(sessionManager).create(PedidoService.class);

        // Cargar productos
        cargarProductos();

        // Botón para ver el carrito antes de confirmar
        btnVerPedido.setOnClickListener(v -> {
            if (carrito.isEmpty()) {
                Toast.makeText(this, "No hay productos en el pedido", Toast.LENGTH_SHORT).show();
            } else {
                abrirCarrito(); // 🔹 Ahora abre la pantalla del carrito
            }
        });
    }

    private void cargarProductos() {
        productoService.getAllProductos().enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Producto> lista = response.body();

                    recycler.setAdapter(new ProductoAdapter(lista, ClienteActivity.this, new ProductoAdapter.OnItemClickListener() {
                        @Override
                        public void onEdit(Producto producto) { /* No aplica para cliente */ }

                        @Override
                        public void onDelete(Producto producto) { /* No aplica para cliente */ }

                        @Override
                        public void onSelect(Producto producto) {
                            agregarAlCarrito(producto);
                        }
                    }));

                } else {
                    Toast.makeText(ClienteActivity.this, "Error al cargar productos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                Toast.makeText(ClienteActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void agregarAlCarrito(Producto producto) {
        boolean yaExiste = false;

        // Si el producto ya está en el carrito, aumentar cantidad
        for (DetallePedido detalle : carrito) {
            if (detalle.getProducto().getIdProducto().equals(producto.getIdProducto())) {
                detalle.setCantidad(detalle.getCantidad() + 1);
                yaExiste = true;
                break;
            }
        }

        if (!yaExiste) {
            carrito.add(new DetallePedido(producto, 1));
        }

        Toast.makeText(this, producto.getNombre() + " agregado al carrito", Toast.LENGTH_SHORT).show();
    }

    private void crearPedido() {
        Long usuarioId = sessionManager.getUserId();
        if (usuarioId == null) {
            Toast.makeText(this, "Usuario no identificado", Toast.LENGTH_SHORT).show();
            return;
        }

        pedidoService.crearPedido(usuarioId, carrito).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ClienteActivity.this, "Pedido creado correctamente", Toast.LENGTH_SHORT).show();
                    carrito.clear();
                } else {
                    Toast.makeText(ClienteActivity.this, "Error al crear pedido", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                Toast.makeText(ClienteActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 🔹 Nuevo método para abrir el carrito
    private void abrirCarrito() {
        Intent intent = new Intent(ClienteActivity.this, CarritoActivity.class);
        intent.putExtra("carrito", new ArrayList<>(carrito)); // Pasar lista del carrito
        startActivity(intent);
    }
}
