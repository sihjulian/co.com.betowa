package com.empresa.qabdd.models;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Etiquetas esperadas en tarjetas y en el panel de filtros aplicados.
 */
public class CriteriosValidacionOferta {

    private final List<String> etiquetasTarjeta;
    private final List<String> etiquetasFiltrosSidebar;

    public CriteriosValidacionOferta(List<String> etiquetasTarjeta, List<String> etiquetasFiltrosSidebar) {
        if (etiquetasTarjeta == null || etiquetasTarjeta.isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un criterio para las tarjetas");
        }
        this.etiquetasTarjeta = Collections.unmodifiableList(etiquetasTarjeta);
        this.etiquetasFiltrosSidebar = etiquetasFiltrosSidebar == null
                ? this.etiquetasTarjeta
                : Collections.unmodifiableList(etiquetasFiltrosSidebar);
    }

    public static CriteriosValidacionOferta presencialTecnologo48Horas() {
        return new CriteriosValidacionOferta(
                List.of("Presencial", "Tecnólogo", "48 horas"),
                List.of("Presencial", "Tecnólogo", "48 horas"));
    }

    public static CriteriosValidacionOferta presencialTecnico48Horas() {
        return new CriteriosValidacionOferta(
                List.of("Presencial", "Técnico", "48 horas"),
                List.of("Presencial", "Técnico", "48 horas"));
    }

    public static CriteriosValidacionOferta virtual48Horas() {
        return new CriteriosValidacionOferta(
                List.of("Virtual", "48 horas"),
                List.of("Virtual"));
    }

    public List<String> getEtiquetasTarjeta() {
        return etiquetasTarjeta;
    }

    public List<String> getEtiquetasFiltrosSidebar() {
        return etiquetasFiltrosSidebar;
    }

    public boolean cumpleTarjeta(String textoTarjeta) {
        String normalizado = textoTarjeta.toLowerCase();
        return etiquetasTarjeta.stream()
                .allMatch(etiqueta -> normalizado.contains(etiqueta.toLowerCase()));
    }

    public boolean cumpleSidebar(String textoSidebar) {
        String normalizado = textoSidebar.toLowerCase();
        return etiquetasFiltrosSidebar.stream()
                .allMatch(etiqueta -> normalizado.contains(etiqueta.toLowerCase()));
    }

    @Override
    public String toString() {
        return Arrays.stream(etiquetasTarjeta.toArray())
                .map(Object::toString)
                .collect(Collectors.joining(", "));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CriteriosValidacionOferta that = (CriteriosValidacionOferta) o;
        return Objects.equals(etiquetasTarjeta, that.etiquetasTarjeta)
                && Objects.equals(etiquetasFiltrosSidebar, that.etiquetasFiltrosSidebar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(etiquetasTarjeta, etiquetasFiltrosSidebar);
    }
}
