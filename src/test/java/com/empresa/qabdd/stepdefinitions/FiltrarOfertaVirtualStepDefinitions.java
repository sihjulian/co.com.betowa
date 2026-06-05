package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.tasks.NavegarAOfertaVirtual;
import io.cucumber.java.es.Cuando;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class FiltrarOfertaVirtualStepDefinitions {

    @Cuando("navega a la oferta virtual")
    public void navegaALaOfertaVirtual() {
        theActorInTheSpotlight().attemptsTo(NavegarAOfertaVirtual.desdeElHome());
    }
}
