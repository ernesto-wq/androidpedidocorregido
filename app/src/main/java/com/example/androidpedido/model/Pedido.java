package com.example.androidpedido.model;

import java.util.List;

public class Pedido {
    private int id;
    private String fecha;
    private String estado;
    private double total;
    private Usuario usuario;
    private List<DetallePedido> detalles;

    // Constructor vacío
    public Pedido() {}

    // Constructor completo
    public Pedido(int id, String fecha, String estado, double total, Usuario usuario, List<DetallePedido> detalles) {
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.usuario = usuario;
        this.detalles = detalles;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }

    // Método para recalcular total
    public void recalcularTotal() {
        double suma = 0.0;
        if (detalles != null) {
            for (DetallePedido d : detalles) {
                suma += d.getSubtotal();
            }
        }
        this.total = suma;
    }
}
