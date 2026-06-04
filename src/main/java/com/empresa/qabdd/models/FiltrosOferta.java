package com.empresa.qabdd.models;

import java.util.Objects;
import java.util.Optional;

/**
 * Criterios de filtrado de la oferta educativa Betowa.
 */
public class FiltrosOferta {

    private final String modalidad;
    private final String nivelFormacion;
    private final String duracion;

    public FiltrosOferta(String modalidad, String nivelFormacion, String duracion) {
        this.modalidad = validarNoVacio(modalidad, "modalidad");
        String nivel = nivelFormacion == null ? null : nivelFormacion.trim();
        this.nivelFormacion = (nivel == null || nivel.isEmpty()) ? null : nivel;
        this.duracion = validarNoVacio(duracion, "duración");
    }

    public static FiltrosOferta presencialTecnologo48Horas() {
        return new FiltrosOferta("presencial", "tecnólogo", "48 horas");
    }

    public static FiltrosOferta presencialTecnico48Horas() {
        return new FiltrosOferta("presencial", "técnico", "48 horas");
    }

    public static FiltrosOferta virtual48Horas() {
        return new FiltrosOferta("virtual", null, "48 horas");
    }

    public String getModalidad() {
        return modalidad;
    }

    public Optional<String> getNivelFormacion() {
        return Optional.ofNullable(nivelFormacion);
    }

    public String getDuracion() {
        return duracion;
    }

    public boolean tieneNivelFormacion() {
        return nivelFormacion != null;
    }

    private static String validarNoVacio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacío");
        }
        return valor.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FiltrosOferta that = (FiltrosOferta) o;
        return modalidad.equalsIgnoreCase(that.modalidad)
                && Objects.equals(
                        nivelFormacion == null ? null : nivelFormacion.toLowerCase(),
                        that.nivelFormacion == null ? null : that.nivelFormacion.toLowerCase())
                && duracion.equalsIgnoreCase(that.duracion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                modalidad.toLowerCase(),
                nivelFormacion == null ? null : nivelFormacion.toLowerCase(),
                duracion.toLowerCase());
    }
}
