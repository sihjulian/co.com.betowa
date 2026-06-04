package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.FiltrosOferta;
import com.empresa.qabdd.tasks.AplicarFiltrosOferta;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions específicos para la característica: Filtrado de oferta educativa presencial en Betowa.
 */
public class FiltrarOfertaPresencialStepDefinitions {

    @Y("aplica los filtros de modalidad presencial, nivel tecnólogo y duración 48 horas")
    public void aplicaLosFiltrosDeModalidadPresencialNivelTecnologoYDuracion48Horas() {
        theActorInTheSpotlight().attemptsTo(AplicarFiltrosOferta.con(
                FiltrosOferta.presencialTecnologo48Horas(),
                CriteriosValidacionOferta.presencialTecnologo48Horas()));
    }
}
