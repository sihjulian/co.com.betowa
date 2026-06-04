package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.questions.ValidacionFiltrosOfertaAplicados;
import com.empresa.qabdd.questions.ValidacionResultadosOferta;
import com.empresa.qabdd.tasks.AbrirPortalBetowa;
import com.empresa.qabdd.tasks.CerrarAvisosIniciales;
import com.empresa.qabdd.tasks.NavegarAOfertaPresencial;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions compartidos por múltiples características del portal Betowa.
 * Agrupa los pasos comunes (Background/Antecedentes y aserciones generales)
 * para evitar la duplicidad de definiciones en Cucumber (DuplicateStepDefinitionException).
 */
public class CommonStepDefinitions {

    @Dado("que el usuario accede al portal oficial Betowa")
    public void queElUsuarioAccedeAlPortalOficialBetowa() {
        theActorInTheSpotlight().wasAbleTo(AbrirPortalBetowa.enLaPaginaPrincipal());
    }

    @Y("cierra los modales o avisos iniciales si están visibles")
    public void cierraLosModalesOAvisosInicialesSiEstanVisibles() {
        theActorInTheSpotlight().attemptsTo(CerrarAvisosIniciales.siEstanVisibles());
    }

    @Cuando("navega a la oferta presencial y a distancia")
    public void navegaALaOfertaPresencialYADistancia() {
        theActorInTheSpotlight().attemptsTo(NavegarAOfertaPresencial.desdeElHome());
    }

    @Entonces("el listado debe mostrar solo programas que cumplen los filtros seleccionados")
    public void elListadoDebeMostrarSoloProgramasQueCumplenLosFiltrosSeleccionados() {
        theActorInTheSpotlight().should(
                seeThat(ValidacionResultadosOferta.segunCriteriosEnSesion()));
    }

    @Y("el resumen de resultados debe reflejar los filtros aplicados")
    public void elResumenDeResultadosDebeReflejarLosFiltrosAplicados() {
        theActorInTheSpotlight().should(
                seeThat(ValidacionFiltrosOfertaAplicados.enSidebar()));
    }
}
