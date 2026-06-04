package com.empresa.qabdd.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Activa un filtro tipo checkbox; usa clic JS si el layout oculta el control.
 */
public class SeleccionarFiltroCheckbox implements Interaction {

    private static final Duration TIMEOUT = Duration.ofSeconds(25);

    private final Target filtro;
    private final boolean soloSiNoEstaActivo;

    public SeleccionarFiltroCheckbox(Target filtro, boolean soloSiNoEstaActivo) {
        this.filtro = filtro;
        this.soloSiNoEstaActivo = soloSiNoEstaActivo;
    }

    public static Interaction siNoEstaActivo(Target filtro) {
        return new SeleccionarFiltroCheckbox(filtro, true);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement checkbox = esperarCheckbox(actor, wait);

        boolean activo = "true".equalsIgnoreCase(checkbox.getAttribute("aria-checked"));
        if (soloSiNoEstaActivo && activo) {
            return;
        }

        if (!activo) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
            try {
                checkbox.click();
            } catch (Exception clickDirecto) {
                js.executeScript("arguments[0].click();", checkbox);
            }
            wait.until(d -> {
                try {
                    return "true".equalsIgnoreCase(
                            esperarCheckbox(actor, wait).getAttribute("aria-checked"));
                } catch (Exception ex) {
                    return false;
                }
            });
        }
    }

    private <T extends Actor> WebElement esperarCheckbox(T actor, WebDriverWait wait) {
        return wait.until(d -> {
            try {
                WebElement elemento = filtro.resolveFor(actor);
                return elemento != null ? elemento : null;
            } catch (Exception ex) {
                return null;
            }
        });
    }
}
