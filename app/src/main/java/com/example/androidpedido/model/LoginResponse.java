package com.example.androidpedido.model;

public class LoginResponse {
    private String token;
    private String nombre;
    private String rol;
    private String email;
    private int id;

    public String getToken() {
        return token;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRol() {
        return rol;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }
}
