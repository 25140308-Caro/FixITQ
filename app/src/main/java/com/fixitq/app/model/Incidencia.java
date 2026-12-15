package com.fixitq.app.model;

import com.google.firebase.firestore.GeoPoint;
import com.google.firebase.firestore.PropertyName;

import java.util.Date;
import java.util.List;

public class Incidencia {

    // 1. Atributos de la incidencia
    private String id;
    private String titulo;
    private String descripcion;
    private String edificio;
    private GeoPoint ubicacion;
    private List<String> fotos;
    private String estatus;
    private String usuarioId;
    private Date timestamp;
    private String plantel;

    // 2. Constructor vacío requerido por Firebase
    public Incidencia() {
    }

    // 3. Constructor completo
    public Incidencia(String id, String titulo,
                      String descripcion, String edificio,
                      GeoPoint ubicacion, List<String> fotos,
                      String estatus, String usuarioId,
                      Date timestamp) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.edificio = edificio;
        this.ubicacion = ubicacion;
        this.fotos = fotos;
        this.estatus = estatus;
        this.usuarioId = usuarioId;
        this.timestamp = timestamp;
    }

    // 4. ID
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // 5. Título
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // 6. Descripción
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // 7. Edificio
    public String getEdificio() {
        return edificio;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    // 8. Ubicación geográfica
    public GeoPoint getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(GeoPoint ubicacion) {
        this.ubicacion = ubicacion;
    }

    // 9. Fotografías
    public List<String> getFotos() {
        return fotos;
    }

    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    // 10. Estado de la incidencia
    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    // 11. Usuario que creó el reporte
    @PropertyName("usuario_id")
    public String getUsuarioId() {
        return usuarioId;
    }

    @PropertyName("usuario_id")
    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    // 12. Fecha y hora del reporte
    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
    public String getPlantel() {
        return plantel;
    }

    public void setPlantel(String plantel) {
        this.plantel = plantel;
    }
}