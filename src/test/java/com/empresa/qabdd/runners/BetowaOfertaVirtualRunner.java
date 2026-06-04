package com.empresa.qabdd.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/Oferta/FiltrarOfertaVirtual.feature",
        glue = {"com.empresa.qabdd.stepdefinitions", "com.empresa.qabdd.hooks"},
        tags = "@cp02",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class BetowaOfertaVirtualRunner {
}
