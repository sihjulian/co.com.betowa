package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.EsperarElemento;
import com.empresa.qabdd.userinterfaces.BetowaOfertaPresencialPage;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavegarAOfertaPresencial implements Task {

    private static final Duration TIMEOUT_NAVEGACION = Duration.ofSeconds(40);

    public static NavegarAOfertaPresencial desdeElHome() {
        return Tasks.instrumented(NavegarAOfertaPresencial.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn(new BetowaOfertaPresencialPage()));

        var driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT_NAVEGACION);
        wait.until(ExpectedConditions.urlContains("modality=P"));
        actor.attemptsTo(
                EsperarElemento.seaVisible(BetowaOfertaUI.RESUMEN_RESULTADOS, TIMEOUT_NAVEGACION)
        );
    }
}
