package com.fixitq.app.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.fixitq.app.repository.AuthRepository;
import com.google.firebase.auth.FirebaseUser;

public class AuthViewModel extends ViewModel {

    private final AuthRepository authRepository;

    private final MutableLiveData<String> mensaje =
            new MutableLiveData<>();

    private final MutableLiveData<String> error =
            new MutableLiveData<>();

    public AuthViewModel() {
        authRepository = new AuthRepository();
    }

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public LiveData<String> getError() {
        return error;
    }

    public void registrarUsuario(
            String nombre,
            String correo,
            String password) {

        authRepository.registrarUsuario(
                nombre,
                correo,
                password,
                new AuthRepository.AuthCallback() {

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

    public void iniciarSesion(
            String correo,
            String password) {

        authRepository.iniciarSesion(
                correo,
                password,
                new AuthRepository.AuthCallback() {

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

    public void cerrarSesion() {
        authRepository.cerrarSesion();
        mensaje.setValue("Sesión cerrada correctamente.");
    }

    public FirebaseUser obtenerUsuarioActual() {
        return authRepository.obtenerUsuarioActual();
    }
}