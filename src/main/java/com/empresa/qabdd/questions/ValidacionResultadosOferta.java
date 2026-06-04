package com.empresa.qabdd.questions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.SesionVariable;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Verifica que cada tarjeta visible cumple los criterios recordados en sesión.
 */
public class ValidacionResultadosOferta implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionResultadosOferta.class);

    public static ValidacionResultadosOferta segunCriteriosEnSesion() {
        return new ValidacionResultadosOferta();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        CriteriosValidacionOferta criterios = actor.recall(SesionVariable.CRITERIOS_VALIDACION.toString());
        if (criterios == null) {
            LOGGER.error("No hay criterios de validación en la sesión del actor");
            return false;
        }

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
