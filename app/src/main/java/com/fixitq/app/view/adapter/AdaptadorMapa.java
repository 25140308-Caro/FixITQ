package com.fixitq.app.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixitq.app.R;
import com.fixitq.app.model.Incidencia;

import java.util.List;

import com.fixitq.app.view.incidencias.MapaIncidenciasActivity;

public class AdaptadorMapa
        extends RecyclerView.Adapter<AdaptadorMapa.MapaViewHolder> {

    private final List<Incidencia> incidencias;
    private final MapaIncidenciasActivity.AlSeleccionarIncidencia listener;

    public AdaptadorMapa(
            List<Incidencia> incidencias,
            MapaIncidenciasActivity.AlSeleccionarIncidencia listener) {

        this.incidencias = incidencias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MapaViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_incidencia, parent, false);

        return new MapaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull MapaViewHolder holder, int position) {

        Incidencia incidencia = incidencias.get(position);

        holder.titulo.setText(incidencia.getTitulo());
        holder.ubicacion.setText(
                incidencia.getPlantel() + " - " + incidencia.getEdificio()
        );
        holder.estado.setText(
                "Abrir ubicación GPS: " + incidencia.getEstatus()
        );

        holder.itemView.setOnClickListener(v ->
                listener.seleccionar(incidencia));
    }

    @Override
    public int getItemCount() {
        return incidencias.size();
    }

    static class MapaViewHolder extends RecyclerView.ViewHolder {

        TextView titulo;
        TextView ubicacion;
        TextView estado;

        MapaViewHolder(@NonNull View itemView) {
            super(itemView);

            titulo = itemView.findViewById(R.id.tvTituloIncidencia);
            ubicacion = itemView.findViewById(R.id.tvPlantelEdificio);
            estado = itemView.findViewById(R.id.tvEstadoIncidencia);
        }
    }
}