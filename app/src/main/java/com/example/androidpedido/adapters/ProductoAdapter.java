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
import com.example.androidpedido.model.Producto;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onEdit(Producto producto);
        void onDelete(Producto producto);
        void onSelect(Producto producto);
    }

    private List<Producto> productos;
    private Context context;
    private OnItemClickListener listener;

    public ProductoAdapter(List<Producto> productos, Context context, OnItemClickListener listener) {
        this.productos = productos;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductoAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoAdapter.ViewHolder holder, int position) {
        Producto producto = productos.get(position);

        holder.txtNombre.setText("Nombre: " + producto.getNombre());
        holder.txtStock.setText("Stock: " + producto.getStock());
        holder.txtPrecio.setText("Precio: $" + producto.getPrecio());

        holder.btnEditar.setOnClickListener(v -> listener.onEdit(producto));
        holder.btnEliminar.setOnClickListener(v -> listener.onDelete(producto));
        holder.itemView.setOnClickListener(v -> listener.onSelect(producto));
    }

    @Override
    public int getItemCount() {
        return productos != null ? productos.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtStock, txtPrecio;
        Button btnEditar, btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtStock = itemView.findViewById(R.id.txtStock);
            txtPrecio = itemView.findViewById(R.id.txtPrecio);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
