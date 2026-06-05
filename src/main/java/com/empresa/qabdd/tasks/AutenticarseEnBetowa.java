package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.EsperarElemento;
import com.empresa.qabdd.models.DatosCredencialesLogin;
import com.empresa.qabdd.userinterfaces.BetowaLoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

import java.time.Duration;

public class AutenticarseEnBetowa implements Task {

    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    private final DatosCredencialesLogin credenciales;

    public AutenticarseEnBetowa(DatosCredencialesLogin credenciales) {
        this.credenciales = credenciales;
    }

    public static AutenticarseEnBetowa con(DatosCredencialesLogin credenciales) {
        return Tasks.instrumented(AutenticarseEnBetowa.class, credenciales);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn(new BetowaLoginUI()),
                EsperarElemento.seaVisible(BetowaLoginUI.TITULO_LOGIN, TIMEOUT),
                Click.on(BetowaLoginUI.BTN_TIPO_DOCUMENTO),
                Click.on(BetowaLoginUI.OPCION_CEDULA_CIUDADANIA),
                EsperarElemento.seaClickeable(BetowaLoginUI.INPUT_NUMERO_DOCUMENTO, TIMEOUT),
                Enter.theValue(credenciales.getNumeroDocumento()).into(BetowaLoginUI.INPUT_NUMERO_DOCUMENTO),
                Enter.theValue(credenciales.getContrasena()).into(BetowaLoginUI.INPUT_CONTRASENA),
                Click.on(BetowaLoginUI.BTN_INICIAR_SESION)
        );
    }
}
