package com.empresa.qabdd.questions;

import com.empresa.qabdd.userinterfaces.BetowaLoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class ValidacionLoginBetowa implements Question<Boolean> {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ValidacionLoginBetowa.class);

    private static final Duration TIMEOUT = Duration.ofSeconds(25);
    private static final String RUTA_LOGIN = "/iniciar-sesion";

    private final String resultadoEsperado;

    public ValidacionLoginBetowa(String resultadoEsperado) {
        this.resultadoEsperado = resultadoEsperado;
    }

    public static ValidacionLoginBetowa es(String resultadoEsperado) {
        return new ValidacionLoginBetowa(resultadoEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = actor.usingAbilityTo(BrowseTheWeb.class).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        if ("exitoso".equalsIgnoreCase(resultadoEsperado)) {
            return loginExitoso(driver, wait);
        }
        if ("fallido".equalsIgnoreCase(resultadoEsperado)) {
            return loginFallido(driver, wait);
        }
        LOGGER.error("Resultado esperado no soportado: {}", resultadoEsperado);
        return false;
    }

    private boolean loginExitoso(WebDriver driver, WebDriverWait wait) {
        try {
            wait.until(d -> !d.getCurrentUrl().contains(RUTA_LOGIN));
            LOGGER.info("Login exitoso. URL actual: {}", driver.getCurrentUrl());
            return true;
        } catch (Exception e) {
            LOGGER.error("No se confirmó el login exitoso. URL: {}", driver.getCurrentUrl());
            return false;
        }
    }

    private boolean loginFallido(WebDriver driver, WebDriverWait wait) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    org.openqa.selenium.By.xpath(
                            "//*[contains(.,'no son válidas') "
                                    + "or contains(.,'algo salió mal') "
                                    + "or contains(.,'Credenciales incorrectas')]")));
            LOGGER.info("Login fallido detectado (credenciales inválidas).");
            return driver.getCurrentUrl().contains(RUTA_LOGIN);
        } catch (Exception e) {
            LOGGER.error("No se detectó el mensaje de credenciales inválidas.");
            return false;
        }
    }
}
