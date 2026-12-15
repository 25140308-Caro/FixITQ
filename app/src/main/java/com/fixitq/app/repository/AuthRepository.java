package com.fixitq.app.repository;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AuthRepository {

    private final FirebaseAuth firebaseAuth;
    private final FirebaseFirestore firestore;

    // Constructor
    public AuthRepository() {
        firebaseAuth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
    }

    // Validar correo institucional
    private boolean esCorreoITQ(String correo) {
        return correo != null
                && correo.trim().toLowerCase(Locale.ROOT)
                .endsWith("@queretaro.tecnm.mx");
    }

    // Registrar usuario
    public void registrarUsuario(
            String nombre,
            String correo,
            String password,
            AuthCallback callback) {

        correo = correo.trim().toLowerCase(Locale.ROOT);
        nombre = nombre.trim();

        if (!esCorreoITQ(correo)) {
            callback.onError(
                    "Debes utilizar un correo institucional @queretaro.tecnm.mx"
            );
            return;
        }

        if (nombre.isEmpty() || password.length() < 6) {
            callback.onError(
                    "Verifica tu nombre y contraseña (mínimo 6 caracteres)."
            );
            return;
        }

        final String correoFinal = correo;
        final String nombreFinal = nombre;

        firebaseAuth.createUserWithEmailAndPassword(
                correoFinal, password
        ).addOnCompleteListener(task -> {

            if (!task.isSuccessful()) {
                callback.onError(
                        task.getException() != null
                                ? task.getException().getMessage()
                                : "No se pudo registrar el usuario."
                );
                return;
            }

            FirebaseUser usuario = firebaseAuth.getCurrentUser();

            if (usuario == null) {
                callback.onError("No se pudo obtener el usuario.");
                return;
            }

            String uid = usuario.getUid();

            Map<String, Object> datos = new HashMap<>();
            datos.put("uid", uid);
            datos.put("nombre", nombreFinal);
            datos.put("correo", correoFinal);
            datos.put("fecha_registro", new Date());

            usuario.sendEmailVerification()
                    .addOnCompleteListener(verificationTask -> {

                        firestore.collection("usuarios")
                                .document(uid)
                                .set(datos)
                                .addOnSuccessListener(unused -> {

                                    if (verificationTask.isSuccessful()) {

                                        firebaseAuth.signOut();

                                        callback.onSuccess(
                                                "Usuario registrado correctamente. "
                                                        + "Revisa tu correo para verificar "
                                                        + "tu cuenta."
                                        );

                                    } else {

                                        callback.onError(
                                                "Tu cuenta y perfil fueron creados, "
                                                        + "pero no se pudo enviar el correo "
                                                        + "de verificación. Inténtalo "
                                                        + "nuevamente más tarde."
                                        );
                                    }
                                })
                                .addOnFailureListener(e ->
                                        callback.onError(
                                                "Error al guardar el perfil: "
                                                        + e.getMessage()
                                        )
                                );
                    });
        });
    }

    // Iniciar sesión
    public void iniciarSesion(
            String correo,
            String password,
            AuthCallback callback) {

        if (correo == null || correo.trim().isEmpty()) {
            callback.onError("Ingresa tu correo institucional.");
            return;
        }

        if (password == null || password.isEmpty()) {
            callback.onError("Ingresa tu contraseña.");
            return;
        }

        correo = correo.trim().toLowerCase(Locale.ROOT);

        if (!esCorreoITQ(correo)) {
            callback.onError(
                    "Utiliza tu correo institucional @queretaro.tecnm.mx"
            );
            return;
        }

        firebaseAuth.signInWithEmailAndPassword(
                correo, password
        ).addOnCompleteListener(task -> {

            if (!task.isSuccessful()) {
                callback.onError(
                        task.getException() != null
                                ? task.getException().getMessage()
                                : "No se pudo iniciar sesión."
                );
                return;
            }

            FirebaseUser usuario = task.getResult().getUser();

            if (usuario == null) {
                firebaseAuth.signOut();
                callback.onError("No se pudo obtener el usuario.");
                return;
            }

            usuario.reload().addOnCompleteListener(reloadTask -> {

                if (!reloadTask.isSuccessful()) {
                    firebaseAuth.signOut();
                    callback.onError(
                            "No se pudo comprobar la verificación del correo."
                    );
                    return;
                }

                if (!usuario.isEmailVerified()) {
                    firebaseAuth.signOut();
                    callback.onError(
                            "Debes verificar tu correo institucional "
                                    + "antes de iniciar sesión."
                    );
                    return;
                }

                callback.onSuccess("Inicio de sesión exitoso.");
            });
        });
    }

    // Cerrar sesión
    public void cerrarSesion() {
        firebaseAuth.signOut();
    }

    // Obtener usuario actual
    public FirebaseUser obtenerUsuarioActual() {
        return firebaseAuth.getCurrentUser();
    }

    // Interfaz para comunicar resultados
    public interface AuthCallback {
        void onSuccess(String mensaje);
        void onError(String error);
    }
}