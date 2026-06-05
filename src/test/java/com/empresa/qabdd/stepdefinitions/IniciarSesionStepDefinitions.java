package com.empresa.qabdd.stepdefinitions;

import com.empresa.qabdd.models.DatosCredencialesLogin;
import com.empresa.qabdd.questions.ValidacionLoginBetowa;
import com.empresa.qabdd.tasks.AutenticarseEnBetowa;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class IniciarSesionStepDefinitions {

    @Cuando("el usuario inicia sesión con tipo de documento {string}, número {string} y contraseña {string}")
    public void elUsuarioIniciaSesionConTipoDeDocumentoNumeroYContrasena(
            String tipoDocumento, String numeroDocumento, String contrasena) {
        DatosCredencialesLogin datosCredencialesLogin =
                new DatosCredencialesLogin(tipoDocumento, numeroDocumento, contrasena);
        theActorInTheSpotlight().attemptsTo(AutenticarseEnBetowa.con(datosCredencialesLogin));
    }

    @Entonces("el sistema debe indicar que el inicio de sesión fue {string}")
    public void elSistemaDebeIndicarQueElInicioDeSesionFue(String resultado) {
        theActorInTheSpotlight().should(seeThat(ValidacionLoginBetowa.es(resultado)));
    }
}
