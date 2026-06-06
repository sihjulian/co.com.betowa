package com.empresa.qabdd.questions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.DatosFiltroOferta;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

public class ValidacionFiltrosOfertaAplicados implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionFiltrosOfertaAplicados.class);

    private final CriteriosValidacionOferta criterios;

    public ValidacionFiltrosOfertaAplicados(CriteriosValidacionOferta criterios) {
        this.criterios = criterios;
    }

    public static ValidacionFiltrosOfertaAplicados reflejan(String modalidad, String nivel, String duracion) {
        return new ValidacionFiltrosOfertaAplicados(
                DatosFiltroOferta.criteriosDesde(modalidad, nivel, duracion));
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            List<WebElementFacade> chips =
                    BetowaOfertaUI.CHIPS_FILTRO_MODALIDAD.resolveAllFor(actor);

            String textoFiltros = chips.stream()
                    .map(chip -> {
                        String etiqueta = chip.getAttribute("aria-label");
                        return etiqueta != null ? etiqueta : chip.getText();
                    })
                    .collect(Collectors.joining(" "))
                    .trim();

            LOGGER.info("Filtros aplicados visibles: {}", textoFiltros);
            return criterios.cumpleSidebar(textoFiltros);
        } catch (Exception e) {
            LOGGER.error("No se pudo validar filtros aplicados: {}", e.getMessage());
            return false;
        }
    }
}
