package com.fixitq.app.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.fixitq.app.model.Incidencia;
import com.fixitq.app.repository.IncidenciaRepository;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.List;

public class IncidenciaViewModel extends ViewModel {

    private final IncidenciaRepository repository;

    private final MutableLiveData<List<Incidencia>> incidencias =
            new MutableLiveData<>(new ArrayList<>());

    private final MutableLiveData<String> mensaje =
            new MutableLiveData<>();

    private final MutableLiveData<String> error =
            new MutableLiveData<>();

    private ListenerRegistration listener;

    public IncidenciaViewModel() {
        repository = new IncidenciaRepository();
    }

    public LiveData<List<Incidencia>> getIncidencias() {
        return incidencias;
    }

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public LiveData<String> getError() {
        return error;
    }

    public void registrarIncidencia(Incidencia incidencia) {

        repository.registrarIncidencia(
                incidencia,
                new IncidenciaRepository.IncidenciaCallback() {

                    @Override
                    public void onSuccess(String resultado) {
                        mensaje.setValue(resultado);
                    }

                    @Override
                    public void onError(String resultado) {
                        error.setValue(resultado);
                    }
                }
        );
    }

    public void cargarMisIncidencias() {

        if (listener != null) {
            listener.remove();
        }

        listener = repository.consultarMisIncidencias(
                new IncidenciaRepository.IncidenciasListaCallback() {

                    @Override
                    public void onSuccess(List<Incidencia> resultado) {
                        incidencias.setValue(resultado);
                    }

                    @Override
                    public void onError(String resultado) {
                        error.setValue(resultado);
                    }
                }
        );
    }

    public void actualizarEstatus(
            String incidenciaId,
            String nuevoEstatus) {

        repository.actualizarEstatus(
                incidenciaId,
                nuevoEstatus,
                new IncidenciaRepository.IncidenciaCallback() {

                    @Override
                    public void onSuccess(String resultado) {
                        mensaje.setValue(resultado);
                    }

                    @Override
                    public void onError(String resultado) {
                        error.setValue(resultado);
                    }
                }
        );
    }

    @Override
    protected void onCleared() {
        super.onCleared();

        if (listener != null) {
            listener.remove();
            listener = null;
        }
    }
}