package com.fixitq.app.model;

import com.google.firebase.firestore.PropertyName;
import java.util.Date;

public class Usuario {

    // 1. Atributos del usuario
    private String uid;
    private String nombre;
    private String correo;
    private Date fechaRegistro;

    // 2. Constructor vacío requerido por Firebase
    public Usuario() {
    }

    // 3. Constructor con parámetros
    public Usuario(String uid, String nombre,
                   String correo, Date fechaRegistro) {
        this.uid = uid;
        this.nombre = nombre;
        this.correo = correo;
        this.fechaRegistro = fechaRegistro;
    }

    // 4. Getters y setters de UID
    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    // 5. Getters y setters de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // 6. Getters y setters de correo
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // 7. Getters y setters de fecha de registro
    @PropertyName("fecha_registro")
    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    @PropertyName("fecha_registro")
    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}