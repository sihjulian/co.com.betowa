package com.empresa.qabdd.utils;

import com.empresa.qabdd.models.FiltrosOferta;

import java.util.Locale;
import java.util.Map;

/**
 * Traduce el lenguaje de negocio (Gherkin) a la URL de oferta del portal Betowa.
 *
 * <p>El portal aplica los filtros de forma fiable mediante parámetros de consulta,
 * mucho más estables que los checkboxes del SPA. Códigos verificados en el sitio:
 * <ul>
 *   <li>Modalidad presencial → {@code modality=A&modality=P} (presencial y a distancia)</li>
 *   <li>Modalidad virtual → {@code modality=V}</li>
 *   <li>Nivel técnico → {@code level=2}</li>
 *   <li>Nivel tecnólogo → {@code level=6}</li>
 *   <li>Nivel operario → {@code level=10}</li>
 *   <li>Duración 48 horas → {@code duration=48}</li>
 * </ul>
 */
public final class FiltroOfertaMapper {

    private static final String BASE_URL = "https://betowa.sena.edu.co/oferta?";

    private static final Map<String, String> MODALIDAD = Map.of(
            "presencial", "modality=A&modality=P",
            "virtual", "modality=V"
    );

    private static final Map<String, String> NIVEL = Map.of(
            "tecnico", "2",
            "tecnologo", "6",
            "operario", "10"
    );

    private static final Map<String, String> DURACION = Map.of(
            "48 horas", "48",
            "48horas", "48"
    );

    private FiltroOfertaMapper() {
    }

    public static String urlOferta(FiltrosOferta filtros) {
        StringBuilder url = new StringBuilder(BASE_URL);
        url.append(paramModalidad(filtros.getModalidad()));
        filtros.getNivelFormacion()
                .ifPresent(nivel -> url.append("&level=").append(codigoNivel(nivel)));
        filtros.getDuracion()
                .ifPresent(duracion -> url.append("&duration=").append(codigoDuracion(duracion)));
        return url.toString();
    }

    private static String paramModalidad(String etiqueta) {
        return resolver(MODALIDAD, etiqueta.toLowerCase(Locale.ROOT), "modalidad");
    }

    private static String codigoNivel(String etiqueta) {
        return resolver(NIVEL, normalizarSinTildes(etiqueta), "nivel de formación");
    }

    private static String codigoDuracion(String etiqueta) {
        String clave = etiqueta.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
        return resolver(DURACION, clave, "duración");
    }

    private static String resolver(Map<String, String> mapa, String clave, String tipo) {
        String valor = mapa.get(clave);
        if (valor == null) {
            throw new IllegalArgumentException(
                    "No existe mapeo de " + tipo + " para la etiqueta: " + clave);
        }
        return valor;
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
}
