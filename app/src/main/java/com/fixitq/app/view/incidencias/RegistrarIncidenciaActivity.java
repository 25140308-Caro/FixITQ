package com.fixitq.app.view.incidencias;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.widget.Button;
import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.fixitq.app.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import com.fixitq.app.model.Incidencia;
import com.fixitq.app.viewmodel.IncidenciaViewModel;
import com.google.firebase.firestore.GeoPoint;

import java.util.ArrayList;
import java.util.Date;

import android.net.Uri;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class RegistrarIncidenciaActivity extends AppCompatActivity {

    private Spinner spPlantel;

    private static final int CODIGO_PERMISO_UBICACION = 100;
    private static final double RADIO_PLANTEL_METROS = 300;

    private static final double LAT_CENTRO = 20.594110;
    private static final double LON_CENTRO = -100.405180;

    private static final double LAT_NORTE = 20.658056;
    private static final double LON_NORTE = -100.389167;

    private TextInputEditText etTitulo;
    private TextInputEditText etDescripcion;

    private Spinner spEdificio;

    private MaterialButton btnAgregarFoto;
    private MaterialButton btnObtenerUbicacion;
    private MaterialButton btnGuardarIncidencia;

    private TextView tvEstadoFoto;
    private TextView tvUbicacion;

    private FusedLocationProviderClient proveedorUbicacion;

    private double latitud;
    private double longitud;

    private boolean ubicacionObtenida = false;

    private IncidenciaViewModel incidenciaViewModel;

    private ImageView ivFotoIncidencia;
    private Uri fotoSeleccionada;

    private ActivityResultLauncher<String[]> selectorImagen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_incidencia);
        ivFotoIncidencia = findViewById(R.id.ivFotoIncidencia);
        Button btnAgregarFoto = findViewById(R.id.btnAgregarFoto);

        btnAgregarFoto.setOnClickListener(v -> {
            selectorImagen.launch(new String[]{"image/*"});
        });
        selectorImagen = registerForActivityResult(
                new ActivityResultContracts.OpenDocument(),
                uri -> {
                    if (uri != null) {
                        try {
                            getContentResolver().takePersistableUriPermission(
                                    uri,
                                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                            );

                            fotoSeleccionada = uri;
                            ivFotoIncidencia.setImageURI(uri);
                            ivFotoIncidencia.setVisibility(View.VISIBLE);
                            tvEstadoFoto.setText("Fotografía seleccionada correctamente.");

                        } catch (Exception e) {
                            Toast.makeText(
                                    this,
                                    "No se pudo conservar el acceso a la fotografía.",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        proveedorUbicacion =
                LocationServices.getFusedLocationProviderClient(this);

        inicializarVistas();
        configurarPlanteles();
        configurarEdificios();
        configurarEventos();
        incidenciaViewModel =
                new androidx.lifecycle.ViewModelProvider(this)
                        .get(IncidenciaViewModel.class);

        observarResultado();
    }

    private void observarResultado() {

        incidenciaViewModel.getMensaje().observe(this, mensaje -> {

            if (mensaje != null) {

                Toast.makeText(this,
                        mensaje,
                        Toast.LENGTH_LONG).show();
                btnGuardarIncidencia.setEnabled(true);

                if (mensaje.equals(
                        "Incidencia registrada correctamente.")) {
                    finish();
                }
            }
        });

        incidenciaViewModel.getError().observe(this, error -> {

            if (error != null) {
                Toast.makeText(this,
                        error,
                        Toast.LENGTH_LONG).show();
                btnGuardarIncidencia.setEnabled(true);
            }
        });
    }

    private void configurarPlanteles() {

        String[] planteles = {
                "Selecciona un plantel",
                "Plantel Centro",
                "Plantel Norte"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                planteles
        );

        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spPlantel.setAdapter(adaptador);
    }

    private void inicializarVistas() {
        spPlantel = findViewById(R.id.spPlantel);

        etTitulo = findViewById(R.id.etTituloIncidencia);
        etDescripcion = findViewById(R.id.etDescripcionIncidencia);

        spEdificio = findViewById(R.id.spEdificio);

        btnAgregarFoto = findViewById(R.id.btnAgregarFoto);
        btnObtenerUbicacion = findViewById(R.id.btnObtenerUbicacion);
        btnGuardarIncidencia = findViewById(R.id.btnGuardarIncidencia);

        tvEstadoFoto = findViewById(R.id.tvEstadoFoto);
        tvUbicacion = findViewById(R.id.tvUbicacion);
    }

    private void configurarEdificios() {

        String[] edificios = {
                "Selecciona un edificio",
                "Edificio A",
                "Edificio B",
                "Edificio C",
                "Edificio D",
                "Edificio E",
                "Laboratorios",
                "Biblioteca",
                "Cafetería",
                "Estacionamiento",
                "Áreas comunes",
                "Otro"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                edificios
        );

        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spEdificio.setAdapter(adaptador);
    }

    private void configurarEventos() {

        btnAgregarFoto.setOnClickListener(view ->
                Toast.makeText(this,
                        "La selección de fotografías se implementará próximamente.",
                        Toast.LENGTH_SHORT).show()
        );

        btnObtenerUbicacion.setOnClickListener(view ->
                verificarPermisoUbicacion()
        );

        btnGuardarIncidencia.setOnClickListener(view ->
                validarFormulario()
        );
    }

    private void verificarPermisoUbicacion() {

        boolean permisoPreciso =
                ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        boolean permisoAproximado =
                ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (permisoPreciso || permisoAproximado) {
            obtenerUbicacion();
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    CODIGO_PERMISO_UBICACION

            );
        }
    }

    private boolean validarUbicacionDentroDelPlantel() {

        double latPlantel;
        double lonPlantel;

        int plantelSeleccionado =
                spPlantel.getSelectedItemPosition();

        if (plantelSeleccionado == 1) {

            latPlantel = LAT_CENTRO;
            lonPlantel = LON_CENTRO;

        } else if (plantelSeleccionado == 2) {

            latPlantel = LAT_NORTE;
            lonPlantel = LON_NORTE;

        } else {
            return false;
        }

        float[] distancia = new float[1];

        Location.distanceBetween(
                latitud,
                longitud,
                latPlantel,
                lonPlantel,
                distancia
        );

        return distancia[0] <= RADIO_PLANTEL_METROS;
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults
        );

        if (requestCode == CODIGO_PERMISO_UBICACION) {

            boolean concedido = false;

            for (int resultado : grantResults) {
                if (resultado == PackageManager.PERMISSION_GRANTED) {
                    concedido = true;
                    break;
                }
            }

            if (concedido) {
                obtenerUbicacion();
            } else {
                Toast.makeText(this,
                        "Necesitamos permiso de ubicación para obtener las coordenadas.",
                        Toast.LENGTH_LONG).show();
            }
        }
    }

    private void obtenerUbicacion() {

        boolean permisoPreciso =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        boolean permisoAproximado =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (!permisoPreciso && !permisoAproximado) {
            return;
        }

        btnObtenerUbicacion.setEnabled(false);
        tvUbicacion.setText("Obteniendo ubicación...");

        CancellationTokenSource cancellationTokenSource =
                new CancellationTokenSource();

        proveedorUbicacion.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cancellationTokenSource.getToken()
        ).addOnSuccessListener(location -> {

            btnObtenerUbicacion.setEnabled(true);

            if (location != null) {

                latitud = location.getLatitude();
                longitud = location.getLongitude();

                ubicacionObtenida = true;

                tvUbicacion.setText(
                        "Latitud: " + latitud
                                + "\nLongitud: " + longitud
                );

                Toast.makeText(this,
                        "Ubicación obtenida correctamente.",
                        Toast.LENGTH_SHORT).show();

            } else {

                ubicacionObtenida = false;

                tvUbicacion.setText(
                        "No fue posible obtener la ubicación."
                );

                Toast.makeText(this,
                        "Comprueba que la ubicación del dispositivo esté activada e inténtalo nuevamente.",
                        Toast.LENGTH_LONG).show();
            }

        }).addOnFailureListener(error -> {

            btnObtenerUbicacion.setEnabled(true);
            ubicacionObtenida = false;

            tvUbicacion.setText("Error al obtener la ubicación.");

            Toast.makeText(this,
                    "Error GPS: " + error.getMessage(),
                    Toast.LENGTH_LONG).show();
        });
    }

    private void validarFormulario() {

        String titulo = obtenerTexto(etTitulo);
        String descripcion = obtenerTexto(etDescripcion);

        if (titulo.isEmpty()) {
            etTitulo.setError("Ingresa el título de la incidencia.");
            etTitulo.requestFocus();
            return;
        }

        if (descripcion.isEmpty()) {
            etDescripcion.setError("Describe el problema.");
            etDescripcion.requestFocus();
            return;
        }

        if (spPlantel.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Selecciona un plantel.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (spEdificio.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Selecciona un edificio.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!ubicacionObtenida) {
            Toast.makeText(this,
                    "Primero debes obtener la ubicación GPS.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        if (!validarUbicacionDentroDelPlantel()) {
            Toast.makeText(this,
                    "Tu ubicación está fuera del área permitida del plantel.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        String plantel = spPlantel.getSelectedItem().toString();
        String edificio = spEdificio.getSelectedItem().toString();

        GeoPoint ubicacion = new GeoPoint(latitud, longitud);

        List<String> fotos = new ArrayList<>();

        if (fotoSeleccionada != null) {
            fotos.add(fotoSeleccionada.toString());
        }

        Incidencia incidencia = new Incidencia(
                null,
                titulo,
                descripcion,
                edificio,
                ubicacion,
                fotos,
                "Pendiente",
                null,
                new Date()
        );

        incidencia.setPlantel(plantel);

        btnGuardarIncidencia.setEnabled(false);

        incidenciaViewModel.registrarIncidencia(incidencia);
    }

    private String obtenerTexto(TextInputEditText campo) {
        return campo.getText() != null
                ? campo.getText().toString().trim()
                : "";
    }
}