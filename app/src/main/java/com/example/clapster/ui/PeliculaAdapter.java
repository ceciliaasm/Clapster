package com.example.clapster.ui;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clapster.R;
import com.example.clapster.data.entity.Pelicula;

import java.util.List;

public class PeliculaAdapter
        extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {
/**
 * Esta clase sirve para mostrar las películas*/
    public interface OnPeliculaClick { //interfaz para pulsar en una película y ver su ficha
        void alPulsar(Pelicula pelicula);
    }

    private List<Pelicula> peliculas;
    private final OnPeliculaClick listener;

    public PeliculaAdapter(List<Pelicula> peliculas, OnPeliculaClick listener) {
        this.peliculas = peliculas;
        this.listener = listener;
    }

    public void actualizar(List<Pelicula> nuevas) { //se usará en próximas actualizaciones
        this.peliculas = nuevas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) { //crea elemento visual
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelicula, parent, false);
        return new PeliculaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PeliculaViewHolder holder, int position) { //rellena los datos
        Pelicula p = peliculas.get(position);
        Context context = holder.itemView.getContext(); //se obtiene el contexto

        int idImagen = context.getResources()
                .getIdentifier(p.portada, "drawable", context.getPackageName()); //se obtiene la imagen
        if (idImagen != 0) { //si hay se guarda para mostrar
            holder.ivPortada.setImageResource(idImagen);
        } else {
            holder.ivPortada.setImageDrawable(null);
        }
        holder.ivPortada.setContentDescription(p.titulo);

        holder.itemView.setOnClickListener(v -> listener.alPulsar(p));
    }

    @Override
    public int getItemCount() {
        return peliculas.size();
    } //tamaño de la lista

    static class PeliculaViewHolder extends RecyclerView.ViewHolder { //guarda los datos de la película
        final ImageView ivPortada;

        PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPortada = itemView.findViewById(R.id.ivPortada); //define que sea la portada
        }
    }
}
