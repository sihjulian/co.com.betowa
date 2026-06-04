package com.empresa.qabdd.questions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.SesionVariable;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionFiltrosOfertaAplicados implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionFiltrosOfertaAplicados.class);

    public static ValidacionFiltrosOfertaAplicados enSidebar() {
        return new ValidacionFiltrosOfertaAplicados();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        CriteriosValidacionOferta criterios = actor.recall(SesionVariable.CRITERIOS_VALIDACION.toString());
        if (criterios == null) {
            LOGGER.error("No hay criterios de validación en la sesión del actor");
            return false;
        }

        try {
            String textoFiltros = Text.of(BetowaOfertaUI.REGION_FILTROS_APLICADOS)
                    .answeredBy(actor)
                    .trim();

            LOGGER.info("Filtros aplicados visibles: {}", textoFiltros);
            return criterios.cumpleSidebar(textoFiltros);
        } catch (Exception e) {
            LOGGER.error("No se pudo validar filtros aplicados: {}", e.getMessage());
            return false;
        }
    }
}
