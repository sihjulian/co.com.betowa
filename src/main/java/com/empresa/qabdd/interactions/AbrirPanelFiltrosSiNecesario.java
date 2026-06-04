package com.empresa.qabdd.interactions;

import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Abre el panel de filtros móvil si el control de referencia no está en el DOM activo.
 */
public class AbrirPanelFiltrosSiNecesario implements Interaction {

    private static final Duration TIMEOUT = Duration.ofSeconds(8);

    private final Target filtroReferencia;

    public AbrirPanelFiltrosSiNecesario(Target filtroReferencia) {
        this.filtroReferencia = filtroReferencia;
    }

    public static Interaction paraFiltro(Target filtroReferencia) {
        return new AbrirPanelFiltrosSiNecesario(filtroReferencia);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        List<org.openqa.selenium.WebElement> filtros;
        try {
            filtros = List.of(filtroReferencia.resolveFor(actor));
        } catch (Exception ex) {
            filtros = List.of();
        }
        if (!filtros.isEmpty()) {
            return;
        }

        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    BetowaOfertaUI.BTN_ABRIR_FILTROS.resolveFor(actor)));
            actor.attemptsTo(Click.on(BetowaOfertaUI.BTN_ABRIR_FILTROS));
        } catch (Exception ignorada) {
            // Viewport amplio: los filtros ya están en el DOM sin botón de apertura
        }
    }
}
