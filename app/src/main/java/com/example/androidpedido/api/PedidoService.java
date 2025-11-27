package com.example.androidpedido.api;

import com.example.androidpedido.model.DetallePedido;
import com.example.androidpedido.model.Pedido;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PedidoService {

    // 🔹 Crear pedido (Cliente autenticado)
    @POST("pedidos")
    Call<String> crearPedido(@Query("usuarioId") Long usuarioId, @Body List<DetallePedido> detalles);

    // 🔹 Listar pedidos de un usuario específico
    @GET("pedidos/usuario/{usuarioId}")
    Call<List<Pedido>> getPedidosByUsuario(@Path("usuarioId") Long usuarioId);

    // 🔹 Listar todos los pedidos (solo ADMIN)
    @GET("pedidos")
    Call<List<Pedido>> getAllPedidos();
}
