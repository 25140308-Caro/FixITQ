package com.fixitq.app.view.incidencias;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fixitq.app.R;
import com.fixitq.app.model.Incidencia;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import com.fixitq.app.view.adapter.AdaptadorMapa;

public class MapaIncidenciasActivity extends AppCompatActivity {

    private RecyclerView rvMapaIncidencias;
    private TextView tvMapaVacio;

    private final List<Incidencia> incidencias = new ArrayList<>();

    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mapa_incidencias);

        rvMapaIncidencias = findViewById(R.id.rvMapaIncidencias);
        tvMapaVacio = findViewById(R.id.tvMapaVacio);

        rvMapaIncidencias.setLayoutManager(
                new LinearLayoutManager(this));

        firestore = FirebaseFirestore.getInstance();

        cargarIncidencias();
    }

    private void cargarIncidencias() {

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            finish();
            return;
        }

        String uid = FirebaseAuth.getInstance()
                .getCurrentUser().getUid();

        firestore.collection("incidencias")
                .whereEqualTo("usuario_id", uid)
                .get()
                .addOnSuccessListener(resultado -> {

                    incidencias.clear();

                    for (var documento : resultado.getDocuments()) {

                        Incidencia incidencia =
                                documento.toObject(Incidencia.class);

                        if (incidencia != null
                                && incidencia.getUbicacion() != null) {
                            incidencias.add(incidencia);
                        }
                    }

                    mostrarIncidencias();
                })
                .addOnFailureListener(error ->
                        Toast.makeText(
                                this,
                                "Error al cargar ubicaciones.",
                                Toast.LENGTH_SHORT
                        ).show()
                );
    }

    private void mostrarIncidencias() {

        if (incidencias.isEmpty()) {
            tvMapaVacio.setVisibility(TextView.VISIBLE);
            rvMapaIncidencias.setAdapter(null);
            return;
        }

        tvMapaVacio.setVisibility(TextView.GONE);

        AdaptadorMapa adapter =
                new AdaptadorMapa(incidencias, incidencia -> {

                    double lat = incidencia.getUbicacion()
                            .getLatitude();

                    double lon = incidencia.getUbicacion()
                            .getLongitude();

                    Uri uri = Uri.parse(
                            "geo:" + lat + "," + lon
                                    + "?q=" + lat + "," + lon
                    );

                    Intent intent = new Intent(
                            Intent.ACTION_VIEW, uri);

                    if (intent.resolveActivity(getPackageManager()) != null) {
                        startActivity(intent);
                    } else {
                        Toast.makeText(
                                this,
                                "No hay una aplicación de mapas disponible.",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });

        rvMapaIncidencias.setAdapter(adapter);
    }

    public interface AlSeleccionarIncidencia {
        void seleccionar(Incidencia incidencia);
    }
}