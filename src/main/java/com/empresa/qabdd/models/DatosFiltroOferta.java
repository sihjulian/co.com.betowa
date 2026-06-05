package com.empresa.qabdd.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Modelo de datos para aplicar y validar filtros de oferta (estilo DatosCotizacion).
 */
public class DatosFiltroOferta {

    private final String modalidad;
    private final String nivelFormacion;
    private final String duracion;

    public DatosFiltroOferta(String modalidad, String nivelFormacion, String duracion) {
        this.modalidad = validarNoVacio(modalidad, "modalidad");
        this.nivelFormacion = normalizarNivel(nivelFormacion);
        this.duracion = validarNoVacio(duracion, "duración");
    }

    public FiltrosOferta aFiltros() {
        return new FiltrosOferta(modalidad, nivelFormacion, duracion);
    }

    public CriteriosValidacionOferta aCriterios() {
        List<String> etiquetasTarjeta = new ArrayList<>();
        etiquetasTarjeta.add(capitalizarModalidad(modalidad));
        if (nivelFormacion != null) {
            etiquetasTarjeta.add(capitalizarNivel(nivelFormacion));
        }
        etiquetasTarjeta.add(duracion);

        List<String> etiquetasSidebar = new ArrayList<>(etiquetasTarjeta);
        if ("virtual".equalsIgnoreCase(modalidad)) {
            etiquetasSidebar = List.of(capitalizarModalidad(modalidad));
        }

        return new CriteriosValidacionOferta(etiquetasTarjeta, etiquetasSidebar);
    }

    public String getModalidad() {
        return modalidad;
    }

    public String getNivelFormacion() {
        return nivelFormacion;
    }

    public String getDuracion() {
        return duracion;
    }

    public static CriteriosValidacionOferta criteriosDesde(
            String modalidad, String nivelFormacion, String duracion) {
        return new DatosFiltroOferta(modalidad, nivelFormacion, duracion).aCriterios();
    }

    private static String normalizarNivel(String nivel) {
        if (nivel == null) {
            return null;
        }
        String valor = nivel.trim();
        if (valor.isEmpty() || "N/A".equalsIgnoreCase(valor) || "na".equalsIgnoreCase(valor)) {
            return null;
        }
        return valor;
    }

    private static String capitalizarModalidad(String modalidad) {
        if ("presencial".equalsIgnoreCase(modalidad)) {
            return "Presencial";
        }
        if ("virtual".equalsIgnoreCase(modalidad)) {
            return "Virtual";
        }
        return modalidad.substring(0, 1).toUpperCase(Locale.ROOT) + modalidad.substring(1).toLowerCase(Locale.ROOT);
    }

    private static String capitalizarNivel(String nivel) {
        if ("tecnologo".equalsIgnoreCase(normalizarSinTildes(nivel))) {
            return "Tecnólogo";
        }
        if ("tecnico".equalsIgnoreCase(normalizarSinTildes(nivel))) {
            return "Técnico";
        }
        return nivel;
    }

    private static String normalizarSinTildes(String texto) {
        return texto.toLowerCase(Locale.ROOT)
                .replace("ó", "o")
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ú", "u")
                .trim();
    }

    private static String validarNoVacio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacío");
        }
        return valor.trim();
    }
}
