package com.example.androidpedido.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.androidpedido.R;
import com.example.androidpedido.api.ApiClient;
import com.example.androidpedido.api.ProductoService;
import com.example.androidpedido.model.Producto;
import com.example.androidpedido.util.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductoFormActivity extends AppCompatActivity {

    private EditText edtNombre, edtPrecio, edtStock;
    private Button btnGuardar;

    private ProductoService productoService;
    private SessionManager sessionManager;
    private Long productoId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_producto_form);

        // Vincular vistas
        edtNombre = findViewById(R.id.edtNombre);
        edtPrecio = findViewById(R.id.edtPrecio);
        edtStock = findViewById(R.id.edtStock);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Inicializar API y sesión
        sessionManager = new SessionManager(this);
        productoService = ApiClient.getClient(sessionManager).create(ProductoService.class);

        // Verificar si es edición
        if (getIntent().hasExtra("productoId")) {
            productoId = getIntent().getLongExtra("productoId", -1);
            cargarProducto(productoId);
        }

        btnGuardar.setOnClickListener(v -> guardarProducto());
    }

    private void cargarProducto(Long id) {
        productoService.getProductoById(id).enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Producto p = response.body();
                    edtNombre.setText(p.getNombre());
                    edtPrecio.setText(String.valueOf(p.getPrecio()));
                    edtStock.setText(String.valueOf(p.getStock()));
                } else {
                    Toast.makeText(ProductoFormActivity.this, "Error al cargar producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                Toast.makeText(ProductoFormActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void guardarProducto() {
        String nombre = edtNombre.getText().toString().trim();
        String precioStr = edtPrecio.getText().toString().trim();
        String stockStr = edtStock.getText().toString().trim();

        if (nombre.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = Double.parseDouble(precioStr);
        int stock = Integer.parseInt(stockStr);

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);

        if (productoId == null || productoId == -1) {
            crearProducto(producto);
        } else {
            producto.setIdProducto(productoId);
            actualizarProducto(producto);
        }
    }

    private void crearProducto(Producto producto) {
        productoService.createProducto(producto).enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProductoFormActivity.this, "Producto guardado correctamente", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                } else {
                    Toast.makeText(ProductoFormActivity.this, "Error al guardar producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                Toast.makeText(ProductoFormActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void actualizarProducto(Producto producto) {
        productoService.updateProducto(producto.getIdProducto(), producto).enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProductoFormActivity.this, "Producto actualizado correctamente", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                } else {
                    Toast.makeText(ProductoFormActivity.this, "Error al actualizar producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                Toast.makeText(ProductoFormActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
