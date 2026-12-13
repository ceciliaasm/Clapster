package com.example.clapster.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clapster.R;
import com.example.clapster.data.entity.Pelicula;

import java.util.List;

public class ResultadoAdapter
        extends RecyclerView.Adapter<ResultadoAdapter.ResultadoViewHolder> {

    public interface OnResultadoClick {
        void alPulsar(Pelicula pelicula);
    }

    private List<Pelicula> peliculas;
    private final OnResultadoClick listener;

    public ResultadoAdapter(List<Pelicula> peliculas, OnResultadoClick listener) {
        this.peliculas = peliculas;
        this.listener = listener;
    }

    public void actualizar(List<Pelicula> nuevas) {
        this.peliculas = nuevas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ResultadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) { //crea la vista
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_resultado, parent, false);
        return new ResultadoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ResultadoViewHolder holder, int position) { //rellena la vista
        Pelicula p = peliculas.get(position);
        Context context = holder.itemView.getContext();

        String anio = (p.fechaEstreno != null && p.fechaEstreno.length() >= 4)
                ? p.fechaEstreno.substring(0, 4) : "";
        holder.tvTitulo.setText(p.titulo + "  " + anio);
        holder.tvDirector.setText("dirigida por " + p.director);

        int idImagen = (p.portada != null)
                ? context.getResources().getIdentifier(p.portada, "drawable",
                context.getPackageName())
                : 0;
        if (idImagen != 0) {
            holder.ivPortada.setImageResource(idImagen);
        } else {
            holder.ivPortada.setImageDrawable(null);
        }

        holder.itemView.setOnClickListener(v -> listener.alPulsar(p));
    }

    @Override
    public int getItemCount() {
        return peliculas.size();
    } //devuelve el tamaño de la lista

    static class ResultadoViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivPortada;
        final TextView tvTitulo;
        final TextView tvDirector;

        ResultadoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPortada = itemView.findViewById(R.id.ivPortadaRes);
            tvTitulo = itemView.findViewById(R.id.tvTituloRes);
            tvDirector = itemView.findViewById(R.id.tvDirectorRes);
        }
    }
}