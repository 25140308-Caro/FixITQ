package com.fixitq.app.view.incidencias;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fixitq.app.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.GeoPoint;

import android.net.Uri;
import android.widget.ImageView;

import android.view.View;
import java.util.List;
import com.fixitq.app.model.Incidencia;


public class DetalleIncidenciaActivity extends AppCompatActivity {

    private ImageView ivDetalleFoto;

    private TextView tvDetalleTitulo;
    private TextView tvDetalleDescripcion;
    private TextView tvDetallePlantel;
    private TextView tvDetalleEdificio;
    private TextView tvDetalleEstatus;
    private TextView tvDetalleUbicacion;

    private FirebaseFirestore firestore;
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_incidencia);
        ivDetalleFoto = findViewById(R.id.ivDetalleFoto);
        firestore = FirebaseFirestore.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();

        inicializarVistas();
        cargarIncidencia();
    }

    private void inicializarVistas() {

        tvDetalleTitulo = findViewById(R.id.tvDetalleTitulo);
        tvDetalleDescripcion = findViewById(R.id.tvDetalleDescripcion);
        tvDetallePlantel = findViewById(R.id.tvDetallePlantel);
        tvDetalleEdificio = findViewById(R.id.tvDetalleEdificio);
        tvDetalleEstatus = findViewById(R.id.tvDetalleEstatus);
        tvDetalleUbicacion = findViewById(R.id.tvDetalleUbicacion);
    }

    private void cargarIncidencia() {

        String incidenciaId =
                getIntent().getStringExtra("incidencia_id");

        FirebaseUser usuario = firebaseAuth.getCurrentUser();

        if (incidenciaId == null || usuario == null) {
            mostrarError("No se pudo identificar la incidencia.");
            return;
        }

        firestore.collection("incidencias")
                .document(incidenciaId)
                .get()
                .addOnSuccessListener(documento -> {

                    if (!documento.exists()) {
                        mostrarError("La incidencia no existe.");
                        return;
                    }

                    String propietario =
                            documento.getString("usuario_id");

                    if (!usuario.getUid().equals(propietario)) {
                        mostrarError("No tienes permiso para consultar este reporte.");
                        return;
                    }

                    tvDetalleTitulo.setText(
                            documento.getString("titulo"));

                    tvDetalleDescripcion.setText(
                            documento.getString("descripcion"));

                    tvDetallePlantel.setText(
                            documento.getString("plantel"));

                    tvDetalleEdificio.setText(
                            documento.getString("edificio"));

                    tvDetalleEstatus.setText(
                            documento.getString("estatus"));

                    GeoPoint ubicacion =
                            documento.getGeoPoint("ubicacion");

                    if (ubicacion != null) {
                        tvDetalleUbicacion.setText(
                                "Latitud: " + ubicacion.getLatitude()
                                        + "\nLongitud: " + ubicacion.getLongitude()
                        );
                    } else {
                        tvDetalleUbicacion.setText(
                                "Ubicación no disponible.");
                    }
                    List<String> fotos = documento.get("fotos") != null
                            ? (List<String>) documento.get("fotos")
                            : null;

                    if (fotos != null && !fotos.isEmpty()) {

                        Uri fotoUri = Uri.parse(fotos.get(0));

                        try {
                            ivDetalleFoto.setImageURI(fotoUri);
                            ivDetalleFoto.setVisibility(View.VISIBLE);

                        } catch (Exception e) {
                            ivDetalleFoto.setVisibility(View.GONE);
                        }

                    } else {
                        ivDetalleFoto.setVisibility(View.GONE);
                    }
                })
                .addOnFailureListener(error ->
                        mostrarError(
                                "No se pudo cargar el reporte: "
                                        + error.getMessage()
                        )
                );
    }

    private void mostrarError(String mensaje) {

        Toast.makeText(this,
                mensaje,
                Toast.LENGTH_LONG).show();

        finish();
    }
}