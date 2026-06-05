package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.tasks.NavegarAOfertaPresencial;
import io.cucumber.java.es.Cuando;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class FiltrarOfertaPresencialStepDefinitions {

    @Cuando("navega a la oferta presencial y a distancia")
    public void navegaALaOfertaPresencialYADistancia() {
        theActorInTheSpotlight().attemptsTo(NavegarAOfertaPresencial.desdeElHome());
    }
}
