package com.fixitq.app.view.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.fixitq.app.R;
import com.fixitq.app.viewmodel.AuthViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etCorreo;
    private TextInputEditText etPassword;

    private MaterialButton btnIniciarSesion;
    private TextView tvIrRegistro;

    private AuthViewModel authViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        inicializarVistas();
        configurarViewModel();
        configurarEventos();
    }

    private void inicializarVistas() {

        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);

        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        tvIrRegistro = findViewById(R.id.tvIrRegistro);
    }

    private void configurarViewModel() {

        authViewModel = new ViewModelProvider(this)
                .get(AuthViewModel.class);

        authViewModel.getMensaje().observe(this, mensaje -> {
            if (mensaje != null) {

                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();

                if (mensaje.equals("Inicio de sesión exitoso.")) {

                    Intent intent = new Intent(
                            LoginActivity.this,
                            com.fixitq.app.MainActivity.class
                    );

                    startActivity(intent);
                    finish();
                }
            }
        });

        authViewModel.getError().observe(this, error -> {

            if (error != null) {
                Toast.makeText(
                        this,
                        error,
                        Toast.LENGTH_LONG
                ).show();
            }

        });
    }

    private void configurarEventos() {

        btnIniciarSesion.setOnClickListener(view -> {

            String correo = obtenerTexto(etCorreo);
            String password = obtenerTexto(etPassword);

            if (correo.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        this,
                        "Completa todos los campos.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            authViewModel.iniciarSesion(correo, password);
        });

        tvIrRegistro.setOnClickListener(view -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );

            startActivity(intent);

        });
    }

    private String obtenerTexto(TextInputEditText campo) {

        return campo.getText() != null
                ? campo.getText().toString().trim()
                : "";
    }
}