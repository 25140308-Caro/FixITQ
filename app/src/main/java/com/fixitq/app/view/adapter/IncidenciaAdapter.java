package com.fixitq.app.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixitq.app.R;
import com.fixitq.app.model.Incidencia;

import java.util.ArrayList;
import java.util.List;

import android.content.Intent;
import com.fixitq.app.view.incidencias.DetalleIncidenciaActivity;

public class IncidenciaAdapter
        extends RecyclerView.Adapter<IncidenciaAdapter.IncidenciaViewHolder> {

    private final List<Incidencia> listaIncidencias;

    public IncidenciaAdapter() {
        listaIncidencias = new ArrayList<>();
    }

    @NonNull
    @Override
    public IncidenciaViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_incidencia, parent, false);

        return new IncidenciaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull IncidenciaViewHolder holder,
            int position) {

        Incidencia incidencia = listaIncidencias.get(position);

        holder.tvTitulo.setText(incidencia.getTitulo());

        String plantel = incidencia.getPlantel() != null
                ? incidencia.getPlantel() : "Plantel no especificado";

        String edificio = incidencia.getEdificio() != null
                ? incidencia.getEdificio() : "Edificio no especificado";

        holder.tvPlantelEdificio.setText(
                plantel + " · " + edificio
        );

        holder.tvDescripcion.setText(
                incidencia.getDescripcion()
        );

        String estatus = incidencia.getEstatus();

        if (estatus == null) {
            estatus = "Pendiente";
        }

        holder.tvEstado.setText("Estado: " + estatus);

        switch (estatus) {
            case "Pendiente":
                holder.tvEstado.setTextColor(
                        android.graphics.Color.rgb(230, 150, 30));
                break;

            case "En proceso":
                holder.tvEstado.setTextColor(
                        android.graphics.Color.rgb(40, 110, 200));
                break;

            case "Resuelta":
                holder.tvEstado.setTextColor(
                        android.graphics.Color.rgb(35, 145, 85));
                break;

            default:
                holder.tvEstado.setTextColor(
                        android.graphics.Color.DKGRAY);
                break;
        }

        holder.itemView.setOnClickListener(view -> {

            Intent intent = new Intent(
                    view.getContext(),
                    DetalleIncidenciaActivity.class
            );

            intent.putExtra(
                    "incidencia_id",
                    incidencia.getId()
            );

            view.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaIncidencias.size();
    }

    public void actualizarLista(List<Incidencia> nuevasIncidencias) {
        listaIncidencias.clear();

        if (nuevasIncidencias != null) {
            listaIncidencias.addAll(nuevasIncidencias);
        }

        notifyDataSetChanged();
    }

    public static class IncidenciaViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvTitulo;
        TextView tvPlantelEdificio;
        TextView tvDescripcion;
        TextView tvEstado;

        public IncidenciaViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitulo = itemView.findViewById(
                    R.id.tvTituloIncidencia);

            tvPlantelEdificio = itemView.findViewById(
                    R.id.tvPlantelEdificio);

            tvDescripcion = itemView.findViewById(
                    R.id.tvDescripcionIncidencia);

            tvEstado = itemView.findViewById(
                    R.id.tvEstadoIncidencia);
        }
    }
}