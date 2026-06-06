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
        this.nivelFormacion = normalizarOpcional(nivelFormacion);
        this.duracion = normalizarOpcional(duracion);
    }

    public static FiltrosOferta presencialTecnologo() {
        return new FiltrosOferta("presencial", "tecnólogo", null);
    }

    public static FiltrosOferta presencialTecnico() {
        return new FiltrosOferta("presencial", "técnico", null);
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

    public Optional<String> getDuracion() {
        return Optional.ofNullable(duracion);
    }

    public boolean tieneNivelFormacion() {
        return nivelFormacion != null;
    }

    public boolean tieneDuracion() {
        return duracion != null;
    }

    private static String normalizarOpcional(String valor) {
        if (valor == null) {
            return null;
        }
        String limpio = valor.trim();
        if (limpio.isEmpty() || "N/A".equalsIgnoreCase(limpio) || "na".equalsIgnoreCase(limpio)) {
            return null;
        }
        return limpio;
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
                && Objects.equals(enMinusculas(nivelFormacion), enMinusculas(that.nivelFormacion))
                && Objects.equals(enMinusculas(duracion), enMinusculas(that.duracion));
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                modalidad.toLowerCase(),
                enMinusculas(nivelFormacion),
                enMinusculas(duracion));
    }

    private static String enMinusculas(String valor) {
        return valor == null ? null : valor.toLowerCase();
    }
}
