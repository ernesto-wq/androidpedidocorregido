package com.example.androidpedido.api;

import com.example.androidpedido.model.Producto;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ProductoService {

    // Obtener todos los productos
    @GET("productos")
    Call<List<Producto>> getAllProductos();

    // Obtener un producto por ID
    @GET("productos/{id}")
    Call<Producto> getProductoById(@Path("id") Long id);

    // Crear producto
    @POST("productos")
    Call<Producto> createProducto(@Body Producto producto);

    // Actualizar producto
    @PUT("productos/{id}")
    Call<Producto> updateProducto(@Path("id") Long id, @Body Producto producto);

    // Eliminar producto
    @DELETE("productos/{id}")
    Call<Void> deleteProducto(@Path("id") Long id);
}
