package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.FiltrosOferta;
import com.empresa.qabdd.tasks.AplicarFiltrosOferta;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions específicos para la característica: Filtrado de oferta presencial técnica en Betowa.
 */
public class FiltrarOfertaPresencialTecnicoStepDefinitions {

    @Y("aplica los filtros de modalidad presencial, nivel técnico y duración 48 horas")
    public void aplicaLosFiltrosDeModalidadPresencialNivelTecnicoYDuracion48Horas() {
        theActorInTheSpotlight().attemptsTo(AplicarFiltrosOferta.con(
                FiltrosOferta.presencialTecnico48Horas(),
                CriteriosValidacionOferta.presencialTecnico48Horas()));
    }
}
