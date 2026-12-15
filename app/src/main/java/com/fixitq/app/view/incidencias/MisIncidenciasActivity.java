package com.fixitq.app.view.incidencias;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fixitq.app.R;
import com.fixitq.app.view.adapter.IncidenciaAdapter;
import com.fixitq.app.viewmodel.IncidenciaViewModel;

public class MisIncidenciasActivity extends AppCompatActivity {

    private RecyclerView rvIncidencias;
    private TextView tvMensajeVacio;

    private IncidenciaAdapter adaptador;
    private IncidenciaViewModel incidenciaViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_incidencias);

        inicializarVistas();
        configurarRecyclerView();
        configurarViewModel();
        observarIncidencias();
    }

    private void inicializarVistas() {

        rvIncidencias = findViewById(R.id.rvIncidencias);
        tvMensajeVacio = findViewById(R.id.tvMensajeVacio);
    }

    private void configurarRecyclerView() {

        adaptador = new IncidenciaAdapter();

        rvIncidencias.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvIncidencias.setAdapter(adaptador);
    }

    private void configurarViewModel() {

        incidenciaViewModel =
                new ViewModelProvider(this)
                        .get(IncidenciaViewModel.class);
    }

    private void observarIncidencias() {

        incidenciaViewModel.getIncidencias()
                .observe(this, incidencias -> {

                    adaptador.actualizarLista(incidencias);

                    boolean listaVacia =
                            incidencias == null || incidencias.isEmpty();

                    tvMensajeVacio.setVisibility(
                            listaVacia ? View.VISIBLE : View.GONE
                    );

                    rvIncidencias.setVisibility(
                            listaVacia ? View.GONE : View.VISIBLE
                    );
                });

        incidenciaViewModel.getError()
                .observe(this, error -> {

                    if (error != null) {
                        Toast.makeText(this,
                                "Error: " + error,
                                Toast.LENGTH_LONG).show();
                    }
                });

        incidenciaViewModel.cargarMisIncidencias();
    }
}
