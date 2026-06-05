package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.questions.ValidacionPortalBetowa;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AccesoPortalBetowaStepDefinitions {

    @Entonces("debe visualizar la sección de oferta educativa con modalidades {string} y {string}")
    public void debeVisualizarLaSeccionDeOfertaEducativaConModalidades(
            String primeraModalidad, String segundaModalidad) {
        theActorInTheSpotlight().should(
                seeThat(ValidacionPortalBetowa.muestraModalidades(primeraModalidad, segundaModalidad)));
    }
}
