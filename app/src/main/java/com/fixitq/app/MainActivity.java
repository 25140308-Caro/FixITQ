package com.fixitq.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fixitq.app.view.auth.LoginActivity;
import com.fixitq.app.viewmodel.AuthViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseUser;
import com.fixitq.app.view.incidencias.RegistrarIncidenciaActivity;
import com.fixitq.app.view.incidencias.MisIncidenciasActivity;

import com.fixitq.app.view.incidencias.MapaIncidenciasActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvBienvenida;

    private MaterialButton btnReportar;
    private MaterialButton btnMisIncidencias;
    private MaterialButton btnMapa;
    private MaterialButton btnCerrarSesion;

    private AuthViewModel authViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        configurarVentanas();
        inicializarVistas();
        configurarViewModel();
        mostrarBienvenida();
        configurarEventos();
    }

    private void configurarVentanas() {
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });
    }

    private void inicializarVistas() {
        tvBienvenida = findViewById(R.id.tvBienvenida);

        btnReportar = findViewById(R.id.btnReportar);
        btnMisIncidencias = findViewById(R.id.btnMisIncidencias);
        btnMapa = findViewById(R.id.btnMapa);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
    }

    private void configurarViewModel() {
        authViewModel = new androidx.lifecycle.ViewModelProvider(this)
                .get(AuthViewModel.class);
    }

    private void mostrarBienvenida() {
        FirebaseUser usuario =
                authViewModel.obtenerUsuarioActual();

        if (usuario != null && usuario.getEmail() != null) {
            tvBienvenida.setText(
                    "¡Bienvenido!\n" + usuario.getEmail());
        } else {
            tvBienvenida.setText("¡Bienvenido a FixITQ!");
        }
    }

    private void configurarEventos() {

        btnReportar.setOnClickListener(view -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    RegistrarIncidenciaActivity.class
            );

            startActivity(intent);

        });

        btnMisIncidencias.setOnClickListener(view -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    MisIncidenciasActivity.class
            );

            startActivity(intent);

        });

        btnMapa.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    MapaIncidenciasActivity.class
            );

            startActivity(intent);
        });

        btnCerrarSesion.setOnClickListener(view -> {
            authViewModel.cerrarSesion();

            Intent intent = new Intent(
                    MainActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}