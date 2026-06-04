package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.CerrarModalesSiVisibles;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CerrarAvisosIniciales implements Task {

    public static CerrarAvisosIniciales siEstanVisibles() {
        return Tasks.instrumented(CerrarAvisosIniciales.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(CerrarModalesSiVisibles.enOrden());
    }
}
