package com.empresa.qabdd.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Espera a que un filtro esté presente en el DOM tras actualizaciones de la SPA.
 */
public class EsperarFiltroEnDom implements Interaction {

    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    private final Target filtro;

    public EsperarFiltroEnDom(Target filtro) {
        this.filtro = filtro;
    }

    public static Interaction paraTarget(Target filtro) {
        return new EsperarFiltroEnDom(filtro);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);
        wait.until(d -> {
            try {
                return filtro.resolveFor(actor) != null;
            } catch (Exception ex) {
                return false;
            }
        });
    }
}
