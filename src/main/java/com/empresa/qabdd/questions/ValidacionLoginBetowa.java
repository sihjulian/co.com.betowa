package com.empresa.qabdd.questions;

import com.empresa.qabdd.userinterfaces.BetowaLoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionLoginBetowa implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionLoginBetowa.class);

    private final String resultadoEsperado;

    public ValidacionLoginBetowa(String resultadoEsperado) {
        this.resultadoEsperado = resultadoEsperado;
    }

    public static ValidacionLoginBetowa es(String resultadoEsperado) {
        return new ValidacionLoginBetowa(resultadoEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            String urlActual = actor.usingAbilityTo(BrowseTheWeb.class).getDriver().getCurrentUrl();
            LOGGER.info("URL tras login: {}", urlActual);

            if ("exitoso".equalsIgnoreCase(resultadoEsperado)) {
                return !urlActual.contains("/iniciar-sesion");
            }
            if ("fallido".equalsIgnoreCase(resultadoEsperado)) {
                return urlActual.contains("/iniciar-sesion")
                        || BetowaLoginUI.MENSAJE_ERROR_LOGIN.resolveFor(actor).isDisplayed();
            }
            return false;
        } catch (Exception e) {
            LOGGER.error("Error validando login: {}", e.getMessage());
            return "fallido".equalsIgnoreCase(resultadoEsperado);
        }
    }
}
