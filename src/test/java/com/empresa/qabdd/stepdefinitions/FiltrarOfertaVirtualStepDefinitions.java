package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.FiltrosOferta;
import com.empresa.qabdd.tasks.AplicarFiltrosOferta;
import com.empresa.qabdd.tasks.NavegarAOfertaVirtual;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions específicos para la característica: Filtrado de oferta educativa virtual en Betowa.
 */
public class FiltrarOfertaVirtualStepDefinitions {

    @Cuando("navega a la oferta virtual")
    public void navegaALaOfertaVirtual() {
        theActorInTheSpotlight().attemptsTo(NavegarAOfertaVirtual.desdeElHome());
    }

    @Y("aplica el filtro de duración 48 horas en la oferta virtual")
    public void aplicaElFiltroDeDuracion48HorasEnLaOfertaVirtual() {
        theActorInTheSpotlight().attemptsTo(AplicarFiltrosOferta.con(
                FiltrosOferta.virtual48Horas(),
                CriteriosValidacionOferta.virtual48Horas()));
    }
}
