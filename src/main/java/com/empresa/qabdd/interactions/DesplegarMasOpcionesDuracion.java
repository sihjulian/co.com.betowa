package com.empresa.qabdd.interactions;

import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;

/**
 * Expande la lista de duraciones cuando el filtro de 48 horas no está en el DOM.
 */
public class DesplegarMasOpcionesDuracion implements Interaction {

    public static Interaction siAplica() {
        return new DesplegarMasOpcionesDuracion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        if (!driver.findElements(By.id("filter-duration-48")).isEmpty()) {
            return;
        }

        try {
            actor.attemptsTo(Click.on(BetowaOfertaUI.BTN_MOSTRAR_MAS_DURACION));
        } catch (Exception ignorada) {
            // La sección ya muestra todas las duraciones
        }
    }
}
