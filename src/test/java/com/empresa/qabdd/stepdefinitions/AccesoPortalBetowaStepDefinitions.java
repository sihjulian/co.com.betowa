package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.questions.ValidacionPortalBetowa;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions específicos para la característica: Acceso al portal principal Betowa.
 */
public class AccesoPortalBetowaStepDefinitions {

    @Entonces("debe visualizar la sección de oferta educativa con modalidades Virtual y Presencial")
    public void debeVisualizarLaSeccionDeOfertaEducativaConModalidadesVirtualYPresencial() {
        theActorInTheSpotlight().should(
                seeThat(ValidacionPortalBetowa.muestraOfertaEducativa()));
    }
}
