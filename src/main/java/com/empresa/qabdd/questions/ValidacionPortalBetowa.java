package com.empresa.qabdd.questions;

import com.empresa.qabdd.userinterfaces.BetowaHomeUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Valida que el home muestre accesos a oferta Virtual y Presencial.
 */
public class ValidacionPortalBetowa implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionPortalBetowa.class);

    public static ValidacionPortalBetowa muestraOfertaEducativa() {
        return new ValidacionPortalBetowa();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            boolean tituloVisible = BetowaHomeUI.TITULO_HOME.resolveFor(actor).isDisplayed();
            boolean virtualVisible = BetowaHomeUI.LINK_OFERTA_VIRTUAL.resolveFor(actor).isDisplayed();
            boolean presencialVisible = BetowaHomeUI.LINK_OFERTA_PRESENCIAL.resolveFor(actor).isDisplayed();

            LOGGER.info("Home: titulo={}, virtual={}, presencial={}",
                    tituloVisible, virtualVisible, presencialVisible);

            return tituloVisible && virtualVisible && presencialVisible;
        } catch (Exception e) {
            LOGGER.error("Error validando portal Betowa: {}", e.getMessage());
            return false;
        }
    }
}
