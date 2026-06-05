package com.empresa.qabdd.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/Autenticacion/IniciarSesion.feature",
        glue = {"com.empresa.qabdd.stepdefinitions", "com.empresa.qabdd.hooks"},
        tags = "@cp05",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class BetowaLoginRunner {
}
