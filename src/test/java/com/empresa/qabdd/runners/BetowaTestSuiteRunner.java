package com.empresa.qabdd.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner principal para ejecutar la suite completa de pruebas de Betowa.
 * 
 * Se ha diseñado este Runner para ejecutar todas las pruebas en un orden lógico y secuencial:
 * 1. Acceso al portal (CP03) - Valida que la aplicación esté disponible y sea accesible (Smoke Test).
 * 2. Filtrar Oferta Presencial Tecnólogo (CP01) - Valida el filtro presencial para tecnólogos.
 * 3. Filtrar Oferta Virtual (CP02) - Valida el filtro para la modalidad virtual.
 * 4. Filtrar Oferta Presencial Técnico (CP04) - Valida el filtro presencial para técnicos.
 * 
 * Al listar de forma explícita los archivos de características (features) en el orden deseado,
 * Cucumber-JVM garantiza que se ejecuten en esa secuencia exacta.
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {
                "src/test/resources/features/Portal/AccesoPortalBetowa.feature",
                "src/test/resources/features/Oferta/FiltrarOfertaPresencial.feature",
                "src/test/resources/features/Oferta/FiltrarOfertaVirtual.feature",
                "src/test/resources/features/Oferta/FiltrarOfertaPresencialTecnico.feature",
                "src/test/resources/features/Autenticacion/IniciarSesion.feature"
        },
        glue = {"com.empresa.qabdd.stepdefinitions", "com.empresa.qabdd.hooks"},
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class BetowaTestSuiteRunner {
    // Clase contenedora vacía que sirve como punto de entrada de ejecución para JUnit y Serenity.
}
