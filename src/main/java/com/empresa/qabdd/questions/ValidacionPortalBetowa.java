package com.empresa.qabdd.questions;

import com.empresa.qabdd.userinterfaces.BetowaHomeUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionPortalBetowa implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionPortalBetowa.class);

    private final String primeraModalidad;
    private final String segundaModalidad;

    public ValidacionPortalBetowa(String primeraModalidad, String segundaModalidad) {
        this.primeraModalidad = primeraModalidad;
        this.segundaModalidad = segundaModalidad;
    }

    public static ValidacionPortalBetowa muestraModalidades(String primera, String segunda) {
        return new ValidacionPortalBetowa(primera, segunda);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            boolean tituloVisible = BetowaHomeUI.TITULO_HOME.resolveFor(actor).isDisplayed();
            String textoVirtual = BetowaHomeUI.LINK_OFERTA_VIRTUAL.resolveFor(actor).getText().toLowerCase();
            String textoPresencial = BetowaHomeUI.LINK_OFERTA_PRESENCIAL.resolveFor(actor).getText().toLowerCase();

            boolean tienePrimera = textoVirtual.contains(primeraModalidad.toLowerCase())
                    || textoPresencial.contains(primeraModalidad.toLowerCase());
            boolean tieneSegunda = textoVirtual.contains(segundaModalidad.toLowerCase())
                    || textoPresencial.contains(segundaModalidad.toLowerCase());

            LOGGER.info("Home: titulo={}, {}={}, {}={}",
                    tituloVisible, primeraModalidad, tienePrimera, segundaModalidad, tieneSegunda);

            return tituloVisible && tienePrimera && tieneSegunda;
        } catch (Exception e) {
            LOGGER.error("Error validando portal Betowa: {}", e.getMessage());
            return false;
        }
    }
}
