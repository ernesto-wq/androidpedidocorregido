package com.example.androidpedido.model;

import java.io.Serializable;

public class DetallePedido implements Serializable {
    private int id;               // ID del detalle
    private Producto producto;    // Producto asociado
    private int cantidad;         // Cantidad del producto
    private double subtotal;      // Subtotal del detalle

    // Constructor vacío (necesario para Retrofit / JSON)
    public DetallePedido() {}

    // Constructor principal
    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.subtotal = producto.getPrecio() * cantidad;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
        // recalcular subtotal al asignar un nuevo producto
        this.subtotal = (producto != null) ? producto.getPrecio() * cantidad : 0.0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        // recalcular subtotal si cambia la cantidad
        this.subtotal = (producto != null) ? producto.getPrecio() * cantidad : 0.0;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
