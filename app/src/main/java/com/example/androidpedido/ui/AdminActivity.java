package com.example.androidpedido.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidpedido.R;
import com.example.androidpedido.adapters.ProductoAdapter;
import com.example.androidpedido.api.ApiClient;
import com.example.androidpedido.api.ProductoService;
import com.example.androidpedido.model.Producto;
import com.example.androidpedido.util.SessionManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_FORM = 1;

    private RecyclerView recycler;
    private ProductoService productoService;
    private SessionManager sessionManager;
    private Button btnAgregarProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        recycler = findViewById(R.id.recyclerProductos);
        btnAgregarProducto = findViewById(R.id.btnAgregarProducto);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        sessionManager = new SessionManager(this);
        productoService = ApiClient.getClient(sessionManager).create(ProductoService.class);

        // 🔹 Cargar productos al iniciar
        cargarProductos();

        // 🔹 Botón para abrir formulario de nuevo producto
        btnAgregarProducto.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ProductoFormActivity.class);
            startActivityForResult(intent, REQUEST_CODE_FORM); // 👈 importante
        });
    }

    // 🔹 Recargar productos al volver del formulario
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_FORM && resultCode == RESULT_OK) {
            cargarProductos(); // 👈 vuelve a traer los productos actualizados
        }
    }

    private void cargarProductos() {
        productoService.getAllProductos().enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Producto> lista = response.body();

                    recycler.setAdapter(new ProductoAdapter(lista, AdminActivity.this, new ProductoAdapter.OnItemClickListener() {
                        @Override
                        public void onEdit(Producto producto) {
                            Intent i = new Intent(AdminActivity.this, ProductoFormActivity.class);
                            i.putExtra("productoId", producto.getIdProducto());
                            startActivityForResult(i, REQUEST_CODE_FORM);
                        }

                        @Override
                        public void onDelete(Producto producto) {
                            eliminarProducto(producto.getIdProducto());
                        }

                        @Override
                        public void onSelect(Producto producto) {
                            // Acción opcional al seleccionar producto
                        }
                    }));

                } else {
                    Toast.makeText(AdminActivity.this, "Error al obtener productos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                Toast.makeText(AdminActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void eliminarProducto(Long id) {
        productoService.deleteProducto(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(AdminActivity.this, "Producto eliminado", Toast.LENGTH_SHORT).show();
                    cargarProductos(); // 👈 recargar lista después de eliminar
                } else {
                    Toast.makeText(AdminActivity.this, "Error al eliminar producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(AdminActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
