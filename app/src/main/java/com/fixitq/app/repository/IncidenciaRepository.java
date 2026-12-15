package com.fixitq.app.repository;

import com.fixitq.app.model.Incidencia;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;

import java.util.HashMap;
import java.util.Map;

public class IncidenciaRepository {

    private final FirebaseFirestore firestore;
    private final FirebaseAuth firebaseAuth;

    // Constructor
    public IncidenciaRepository() {
        firestore = FirebaseFirestore.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();
    }

    // Registrar una nueva incidencia
    public void registrarIncidencia(
            Incidencia incidencia,
            IncidenciaCallback callback) {

        FirebaseUser usuario = firebaseAuth.getCurrentUser();

        if (usuario == null) {
            callback.onError("Debes iniciar sesión.");
            return;
        }

        if (incidencia == null
                || incidencia.getPlantel() == null
                || incidencia.getPlantel().trim().isEmpty()
                || incidencia.getTitulo() == null
                || incidencia.getTitulo().trim().isEmpty()
                || incidencia.getDescripcion() == null
                || incidencia.getDescripcion().trim().isEmpty()
                || incidencia.getEdificio() == null
                || incidencia.getUbicacion() == null) {

            callback.onError("Completa los datos obligatorios.");
            return;
        }

        if (!usuario.isEmailVerified()) {
            callback.onError("Debes verificar tu correo institucional.");
            return;
        }

        String uid = usuario.getUid();

        // Generar identificador automáticamente
        String id = firestore.collection("incidencias")
                .document().getId();

        incidencia.setId(id);
        incidencia.setUsuarioId(uid);
        incidencia.setEstatus("Pendiente");

        Map<String, Object> datos = new HashMap<>();

        datos.put("id", id);
        datos.put("titulo", incidencia.getTitulo().trim());
        datos.put("descripcion", incidencia.getDescripcion().trim());
        datos.put("plantel", incidencia.getPlantel());
        datos.put("edificio", incidencia.getEdificio());
        datos.put("ubicacion", incidencia.getUbicacion());
        datos.put("fotos", incidencia.getFotos());
        datos.put("estatus", "Pendiente");
        datos.put("usuario_id", uid);
        datos.put("timestamp", incidencia.getTimestamp());

        firestore.collection("incidencias")
                .document(id)
                .set(datos)
                .addOnSuccessListener(unused ->
                        callback.onSuccess(
                                "Incidencia registrada correctamente."
                        )
                )
                .addOnFailureListener(e ->
                        callback.onError(
                                "Error al registrar: " + e.getMessage()
                        )
                );
    }

    // Consultar incidencias del usuario actual en tiempo real
    public ListenerRegistration consultarMisIncidencias(
            IncidenciasListaCallback callback) {

        FirebaseUser usuario = firebaseAuth.getCurrentUser();

        if (usuario == null) {
            callback.onError("Debes iniciar sesión.");
            return null;
        }

        return firestore.collection("incidencias")
                .whereEqualTo("usuario_id", usuario.getUid())
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .addSnapshotListener((snapshot, error) -> {

                    if (error != null) {
                        callback.onError(error.getMessage());
                        return;
                    }

                    if (snapshot != null) {
                        callback.onSuccess(
                                snapshot.toObjects(Incidencia.class)
                        );
                    }
                });
    }

    // Actualizar estado: operación exclusiva para administradores
    public void actualizarEstatus(
            String incidenciaId,
            String nuevoEstatus,
            IncidenciaCallback callback) {

        if (incidenciaId == null || incidenciaId.trim().isEmpty()) {
            callback.onError("Identificador de incidencia inválido.");
            return;
        }

        if (!"Pendiente".equals(nuevoEstatus)
                && !"En proceso".equals(nuevoEstatus)
                && !"Resuelta".equals(nuevoEstatus)) {

            callback.onError("El estado indicado no es válido.");
            return;
        }

        FirebaseUser usuario = firebaseAuth.getCurrentUser();

        if (usuario == null) {
            callback.onError("Debes iniciar sesión.");
            return;
        }

        if (!usuario.isEmailVerified()) {
            callback.onError("Debes verificar tu correo.");
            return;
        }

        firestore.collection("incidencias")
                .document(incidenciaId)
                .update("estatus", nuevoEstatus)
                .addOnSuccessListener(unused ->
                        callback.onSuccess("Estado actualizado.")
                )
                .addOnFailureListener(e ->
                        callback.onError(
                                "No se pudo actualizar: " + e.getMessage()
                        )
                );
    }

    // Callbacks para comunicar resultados
    public interface IncidenciaCallback {
        void onSuccess(String mensaje);
        void onError(String error);
    }

    public interface IncidenciasListaCallback {
        void onSuccess(java.util.List<Incidencia> incidencias);
        void onError(String error);
    }
}