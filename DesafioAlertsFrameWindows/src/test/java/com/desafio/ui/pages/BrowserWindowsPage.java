package com.desafio.ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor; // Importação necessária

public class BrowserWindowsPage {
    private final WebDriver driver;

    public BrowserWindowsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // --- Localizadores de Navegação (Página Inicial) ---
    // Localiza o cartão principal "Alerts, Frame & Windows" pelo texto do cabeçalho h5
    @FindBy(xpath = " //*[@id=\"app\"]/div/div/div[2]/div/div[3]")
    public WebElement alertsFrameWindowsCard;

    // Localiza o item de sub-menu "Browser Windows"
    @FindBy(xpath = "//span[text()='Browser Windows']")
    public WebElement browserWindowsSubmenu;

    // --- Localizadores da Página de Browser Windows ---
    // Localizador CORRETO para o botão "New Window" que abre a nova janela
    @FindBy(id = "windowButton")
    public WebElement newWindowButton;

    // --- Localizador do Conteúdo na Nova Janela ---
    // Localizador CORRETO para o texto dentro da nova janela
    @FindBy(id = "sampleHeading")
    public WebElement samplePageText;


    // --- Ações ---

    /**
     * Navega da página inicial até a página de Browser Windows.
     * O driver deve estar na URL base (https://demoqa.com/).
     */
    public void navigateToBrowserWindows() {
        // Clica no cartão principal (Geralmente funciona sem problemas)
        alertsFrameWindowsCard.click();

        // 1. DECLARAÇÃO E INICIALIZAÇÃO DO JAVASCRIPT EXECUTOR
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // --- LÓGICA DE CLIQUE ROBUSTO NO SUBMENU ---
        try {
            // Tenta o clique padrão primeiro
            browserWindowsSubmenu.click();
        } catch (Exception e) {
            // Se falhar (por intercepção, não visível, ou fora do viewport), usa JS
            System.out.println("Clique padrão no submenu falhou. Tentando rolagem e clique via JavaScript.");

            // 2. Rola até o elemento
            js.executeScript("arguments[0].scrollIntoView(true);", browserWindowsSubmenu);

            // 3. Força o clique via JavaScript
            js.executeScript("arguments[0].click();", browserWindowsSubmenu);
        }
    }

    /**
     * Clica no botão para abrir uma nova janela ou aba.
     */
    public void clickNewWindowButton() {
        newWindowButton.click();
    }
}
