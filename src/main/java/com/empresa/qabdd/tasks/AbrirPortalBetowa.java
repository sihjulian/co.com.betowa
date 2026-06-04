package com.empresa.qabdd.tasks;

import com.empresa.qabdd.userinterfaces.BetowaHomeUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPortalBetowa implements Task {

    public static AbrirPortalBetowa enLaPaginaPrincipal() {
        return Tasks.instrumented(AbrirPortalBetowa.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn(new BetowaHomeUI()));
    }
}
