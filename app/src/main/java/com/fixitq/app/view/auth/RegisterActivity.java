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

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNombre;
    private TextInputEditText etCorreo;
    private TextInputEditText etPassword;
    private TextInputEditText etConfirmarPassword;

    private MaterialButton btnRegistrar;
    private TextView tvIrLogin;

    private AuthViewModel authViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        inicializarVistas();
        configurarViewModel();
        configurarEventos();
    }

    private void inicializarVistas() {

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreoRegistro);
        etPassword = findViewById(R.id.etPasswordRegistro);
        etConfirmarPassword = findViewById(R.id.etConfirmarPassword);

        btnRegistrar = findViewById(R.id.btnRegistrar);
        tvIrLogin = findViewById(R.id.tvIrLogin);
    }

    private void configurarViewModel() {

        authViewModel = new ViewModelProvider(this)
                .get(AuthViewModel.class);

        authViewModel.getMensaje().observe(this, mensaje -> {

            if (mensaje != null) {

                Toast.makeText(
                        this,
                        mensaje,
                        Toast.LENGTH_LONG
                ).show();

                if (mensaje.startsWith("Usuario registrado correctamente.")) {

                    Intent intent = new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    );

                    startActivity(intent);
                    finish();
                }
            }
        });

        authViewModel.getError().observe(this, error -> {

            if (error != null) {

                btnRegistrar.setEnabled(true);

                Toast.makeText(
                        this,
                        error,
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void configurarEventos() {

        btnRegistrar.setOnClickListener(view -> {

            String nombre = obtenerTexto(etNombre);
            String correo = obtenerTexto(etCorreo);
            String password = obtenerTexto(etPassword);
            String confirmarPassword =
                    obtenerTexto(etConfirmarPassword);

            if (nombre.isEmpty()
                    || correo.isEmpty()
                    || password.isEmpty()
                    || confirmarPassword.isEmpty()) {

                mostrarMensaje("Completa todos los campos.");
                return;
            }

            if (!correo.toLowerCase().endsWith("@queretaro.tecnm.mx")) {

                mostrarMensaje(
                        "Utiliza tu correo institucional @queretaro.tecnm.mx"
                );
                return;
            }

            if (password.length() < 6) {

                mostrarMensaje(
                        "La contraseña debe tener al menos 6 caracteres."
                );
                return;
            }

            if (!password.equals(confirmarPassword)) {

                mostrarMensaje(
                        "Las contraseñas no coinciden."
                );
                return;
            }

            btnRegistrar.setEnabled(false);

            authViewModel.registrarUsuario(
                    nombre,
                    correo,
                    password
            );
        });

        tvIrLogin.setOnClickListener(view -> {

            Intent intent = new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);
            finish();
        });
    }

    private String obtenerTexto(TextInputEditText campo) {

        return campo.getText() != null
                ? campo.getText().toString().trim()
                : "";
    }

    private void mostrarMensaje(String mensaje) {

        Toast.makeText(
                this,
                mensaje,
                Toast.LENGTH_LONG
        ).show();
    }
}
