package com.empresa.qabdd.utils;

import com.empresa.qabdd.models.FiltrosOferta;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.screenplay.targets.Target;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Traduce etiquetas del lenguaje de negocio (Gherkin) a Targets del DOM.
 */
public final class FiltroOfertaMapper {

    private static final Map<String, Target> MODALIDAD = Map.of(
            "presencial", BetowaOfertaUI.FILTRO_MODALIDAD_PRESENCIAL,
            "virtual", BetowaOfertaUI.FILTRO_MODALIDAD_VIRTUAL
    );

    private static final Map<String, Target> NIVEL = Map.of(
            "tecnologo", BetowaOfertaUI.FILTRO_NIVEL_TECNOLOGO,
            "tecnólogo", BetowaOfertaUI.FILTRO_NIVEL_TECNOLOGO,
            "tecnico", BetowaOfertaUI.FILTRO_NIVEL_TECNICO,
            "técnico", BetowaOfertaUI.FILTRO_NIVEL_TECNICO
    );

    private static final Map<String, Target> DURACION = Map.of(
            "48 horas", BetowaOfertaUI.FILTRO_DURACION_48_HORAS,
            "48horas", BetowaOfertaUI.FILTRO_DURACION_48_HORAS
    );

    private FiltroOfertaMapper() {
    }

    public static Target aTargetModalidad(String etiqueta) {
        return resolver(MODALIDAD, etiqueta.toLowerCase(Locale.ROOT), "modalidad");
    }

    public static Target aTargetNivel(String etiqueta) {
        return resolver(NIVEL, normalizarSinTildes(etiqueta), "nivel de formación");
    }

    public static Target aTargetDuracion(String etiqueta) {
        String clave = etiqueta.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
        return resolver(DURACION, clave, "duración");
    }

    public static Map<Target, Boolean> ordenDeAplicacion(FiltrosOferta filtros) {
        Map<Target, Boolean> orden = new LinkedHashMap<>();
        orden.put(aTargetModalidad(filtros.getModalidad()), true);
        filtros.getNivelFormacion().ifPresent(nivel ->
                orden.put(aTargetNivel(nivel), false));
        orden.put(aTargetDuracion(filtros.getDuracion()), false);
        return orden;
    }

    private static Target resolver(Map<String, Target> mapa, String clave, String tipo) {
        Target target = mapa.get(clave);
        if (target == null) {
            throw new IllegalArgumentException(
                    "No existe mapeo de " + tipo + " para la etiqueta: " + clave);
        }
        return target;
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
