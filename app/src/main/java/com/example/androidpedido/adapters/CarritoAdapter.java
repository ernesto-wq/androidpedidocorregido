package com.example.androidpedido.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidpedido.R;
import com.example.androidpedido.model.DetallePedido;

import java.util.List;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.ViewHolder> {

    private List<DetallePedido> carrito;
    private Context context;
    private OnEliminarClickListener listener;

    // 🔹 Interfaz para eliminar productos del carrito
    public interface OnEliminarClickListener {
        void onEliminar(DetallePedido detalle);
    }

    // 🔹 Constructor
    public CarritoAdapter(List<DetallePedido> carrito, Context context, OnEliminarClickListener listener) {
        this.carrito = carrito;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_carrito, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DetallePedido detalle = carrito.get(position);

        holder.txtNombreProducto.setText(detalle.getProducto().getNombre());
        holder.txtPrecioUnitario.setText(String.format("S/ %.2f", detalle.getProducto().getPrecio()));
        holder.txtCantidad.setText("Cantidad: " + detalle.getCantidad());
        holder.txtSubtotal.setText(String.format("Subtotal: S/ %.2f", detalle.getSubtotal()));

        holder.btnEliminar.setOnClickListener(v -> listener.onEliminar(detalle));
    }

    @Override
    public int getItemCount() {
        return carrito.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreProducto, txtPrecioUnitario, txtCantidad, txtSubtotal;
        Button btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreProducto = itemView.findViewById(R.id.txtNombreProductoCarrito);
            txtPrecioUnitario = itemView.findViewById(R.id.txtPrecioUnitarioCarrito);
            txtCantidad = itemView.findViewById(R.id.txtCantidadCarrito);
            txtSubtotal = itemView.findViewById(R.id.txtSubtotalCarrito);
            btnEliminar = itemView.findViewById(R.id.btnEliminarCarrito);
        }
    }
}
