package com.desafio.ui.steps;

import com.desafio.hooks.WebDriverSetup;
import com.desafio.ui.pages.BrowserWindowsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
import static org.junit.Assert.assertTrue;

public class BrowserWindowsSteps {

    private final WebDriver driver = WebDriverSetup.driver;
    private final BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage(driver);
    private String mainWindowHandle;

    @Given("que estou na página inicial do DemoQA")
    public void que_estou_na_pagina_inicial_do_demoqa() {
        // O Hook já navega para a URL base. Capturamos a janela principal.
        mainWindowHandle = driver.getWindowHandle();
    }

    @And("eu navego para o sub-menu {string}")
    public void eu_navego_para_o_sub_menu(String subMenu)
    {
        browserWindowsPage.navigateToBrowserWindows();
    }

    @When("eu clico no botão {string} para abrir uma nova janela")
    public void eu_clico_no_botao_para_abrir_uma_nova_janela(String button) {
        browserWindowsPage.clickNewWindowButton();
    }

    @Then("uma nova janela deve ser aberta e conter a mensagem {string}")
    public void uma_nova_janela_deve_ser_aberta_e_conter_a_mensagem(String expectedText) {
        // 1. Espera por uma nova janela ser aberta
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        // 2. Itera sobre todas as janelas/abas
        Set<String> allWindowHandles = driver.getWindowHandles();

        for (String handle : allWindowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                // 3. Muda o foco para a nova janela
                driver.switchTo().window(handle);
                break;
            }
        }

        // 4. Valida o texto na nova janela
        String actualText = browserWindowsPage.samplePageText.getText();
        assertTrue("O texto da nova janela não corresponde. Esperado: '" + expectedText + "', Encontrado: '" + actualText + "'",
                actualText.contains(expectedText));
    }

    @And("eu fecho a nova janela e volto para a janela principal")
    public void eu_fecho_a_nova_janela_e_volto_para_a_janela_principal() {
        // 1. Fecha a janela atual (a nova janela)
        driver.close();

        // 2. Volta o foco para a janela principal original
        driver.switchTo().window(mainWindowHandle);

        // 3. Validação implícita: verifica se o título da janela principal voltou
        assertTrue("Não foi possível retornar à janela principal.",
                driver.getTitle().contains("DEMOQA"));
    }
}