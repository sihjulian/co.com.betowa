package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.models.DatosFiltroOferta;
import com.empresa.qabdd.questions.ValidacionFiltrosOfertaAplicados;
import com.empresa.qabdd.questions.ValidacionResultadosOferta;
import com.empresa.qabdd.tasks.AplicarFiltrosOferta;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OfertaComunStepDefinitions {

    @Y("aplica los filtros de modalidad {string}, nivel {string} y duración {string}")
    public void aplicaLosFiltrosDeModalidadNivelYDuracion(
            String modalidad, String nivel, String duracion) {
        DatosFiltroOferta datosFiltroOferta = new DatosFiltroOferta(modalidad, nivel, duracion);
        theActorInTheSpotlight().attemptsTo(AplicarFiltrosOferta.con(datosFiltroOferta));
    }

    @Entonces("el listado debe mostrar programas con modalidad {string}, nivel {string} y duración {string}")
    public void elListadoDebeMostrarProgramasConModalidadNivelYDuracion(
            String modalidad, String nivel, String duracion) {
        theActorInTheSpotlight().should(
                seeThat(ValidacionResultadosOferta.cumplen(modalidad, nivel, duracion)));
    }

    @Y("el resumen de resultados debe reflejar modalidad {string}, nivel {string} y duración {string}")
    public void elResumenDeResultadosDebeReflejarModalidadNivelYDuracion(
            String modalidad, String nivel, String duracion) {
        theActorInTheSpotlight().should(
                seeThat(ValidacionFiltrosOfertaAplicados.reflejan(modalidad, nivel, duracion)));
    }
}
