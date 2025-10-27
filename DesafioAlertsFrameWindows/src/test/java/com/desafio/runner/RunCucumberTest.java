package com.desafio.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class) // Usa o Runner do Cucumber para JUnit 4
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.desafio"}, // Encontra Steps e Hooks
        tags = "@BrowserWindows", // Roda apenas o cenário de Browser Windows
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report.html", // Relatórios Maven
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class RunCucumberTest {
    // A classe fica vazia.
}