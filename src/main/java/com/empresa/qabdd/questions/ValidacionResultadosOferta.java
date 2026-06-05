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

public class ValidacionResultadosOferta implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionResultadosOferta.class);

    private final CriteriosValidacionOferta criterios;

    public ValidacionResultadosOferta(CriteriosValidacionOferta criterios) {
        this.criterios = criterios;
    }

    public static ValidacionResultadosOferta cumplen(String modalidad, String nivel, String duracion) {
        return new ValidacionResultadosOferta(
                DatosFiltroOferta.criteriosDesde(modalidad, nivel, duracion));
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            List<WebElementFacade> tarjetas =
                    BetowaOfertaUI.TARJETAS_PROGRAMA.resolveAllFor(actor);

            if (tarjetas.isEmpty()) {
                LOGGER.warn("No hay programas visibles tras aplicar los filtros");
                return false;
            }

            for (WebElementFacade tarjeta : tarjetas) {
                String texto = tarjeta.getText();
                if (!criterios.cumpleTarjeta(texto)) {
                    LOGGER.error("Tarjeta no cumple [{}]: {}",
                            criterios, texto.substring(0, Math.min(120, texto.length())));
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            LOGGER.error("Error validando resultados: {}", e.getMessage());
            return false;
        }
    }
}
