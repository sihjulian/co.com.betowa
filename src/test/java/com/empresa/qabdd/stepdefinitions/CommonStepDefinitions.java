package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.tasks.AbrirPortalBetowa;
import com.empresa.qabdd.tasks.CerrarAvisosIniciales;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CommonStepDefinitions {

    @Dado("que el usuario accede al portal oficial Betowa")
    public void queElUsuarioAccedeAlPortalOficialBetowa() {
        theActorInTheSpotlight().wasAbleTo(AbrirPortalBetowa.enLaPaginaPrincipal());
    }

    @Y("cierra los modales o avisos iniciales si están visibles")
    public void cierraLosModalesOAvisosInicialesSiEstanVisibles() {
        theActorInTheSpotlight().attemptsTo(CerrarAvisosIniciales.siEstanVisibles());
    }
}
