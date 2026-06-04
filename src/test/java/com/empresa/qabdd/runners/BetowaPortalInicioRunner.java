package com.empresa.qabdd.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/Portal/AccesoPortalBetowa.feature",
        glue = {"com.empresa.qabdd.stepdefinitions", "com.empresa.qabdd.hooks"},
        tags = "@cp03",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class BetowaPortalInicioRunner {
}
