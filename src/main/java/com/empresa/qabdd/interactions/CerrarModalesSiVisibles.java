package com.empresa.qabdd.interactions;

import com.empresa.qabdd.userinterfaces.BetowaHomeUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Cierra overlays que bloquean la interacción (orden: banners → modal → aviso).
 */
public class CerrarModalesSiVisibles implements Interaction {

    private static final Duration TIMEOUT_CORTO = Duration.ofSeconds(4);

    private static final List<Target> BOTONES_CIERRE = List.of(
            BetowaHomeUI.BTN_CERRAR_BANNERS_PROMOCIONALES,
            BetowaHomeUI.BTN_CERRAR_MODAL,
            BetowaHomeUI.BTN_CERRAR_AVISO
    );

    public static Interaction enOrden() {
        return new CerrarModalesSiVisibles();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT_CORTO);

        for (Target boton : BOTONES_CIERRE) {
            try {
                wait.until(d -> {
                    try {
                        return boton.resolveFor(actor).isDisplayed() && boton.resolveFor(actor).isEnabled();
                    } catch (Exception ex) {
                        return false;
                    }
                });
                actor.attemptsTo(Click.on(boton));
                esperarBreve();
            } catch (Exception ignorada) {
                // El modal no está presente; continuar con el siguiente
            }
        }
    }

    private void esperarBreve() {
        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
