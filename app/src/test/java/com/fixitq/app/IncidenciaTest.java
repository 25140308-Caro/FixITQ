package com.fixitq.app;

import com.fixitq.app.model.Incidencia;
import com.google.firebase.firestore.GeoPoint;

import org.junit.Test;

import java.util.Arrays;
import java.util.Date;

import static org.junit.Assert.*;

public class IncidenciaTest {

    @Test
    public void verificarDatosDeIncidencia() {

        Date fecha = new Date();
        GeoPoint ubicacion = new GeoPoint(20.594110, -100.405180);

        Incidencia incidencia = new Incidencia(
                "123",
                "Fuga de agua",
                "Hay una fuga en el pasillo",
                "Edificio A",
                ubicacion,
                Arrays.asList("foto1"),
                "Pendiente",
                "usuario123",
                fecha
        );

        incidencia.setPlantel("Plantel Centro");

        assertEquals("123", incidencia.getId());
        assertEquals("Fuga de agua", incidencia.getTitulo());
        assertEquals("Hay una fuga en el pasillo", incidencia.getDescripcion());
        assertEquals("Edificio A", incidencia.getEdificio());
        assertEquals("Pendiente", incidencia.getEstatus());
        assertEquals("usuario123", incidencia.getUsuarioId());
        assertEquals("Plantel Centro", incidencia.getPlantel());
        assertEquals(1, incidencia.getFotos().size());
        assertEquals(fecha, incidencia.getTimestamp());
        assertEquals(20.594110,
                incidencia.getUbicacion().getLatitude(), 0.000001);
    }
}