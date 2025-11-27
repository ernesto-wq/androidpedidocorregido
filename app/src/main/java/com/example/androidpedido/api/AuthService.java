package com.example.androidpedido.api;

import com.example.androidpedido.model.LoginRequest;
import com.example.androidpedido.model.LoginResponse;
import com.example.androidpedido.model.RegisterResponse;
import com.example.androidpedido.model.Usuario;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthService {

    // 🔹 Endpoint para iniciar sesión
    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    // 🔹 Endpoint para registrar usuario
    @POST("auth/register")
    Call<RegisterResponse> register(@Body Usuario usuario);
}
