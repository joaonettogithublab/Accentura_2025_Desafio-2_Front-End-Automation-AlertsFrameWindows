package com.desafio.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver; // Importação para Edge
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class WebDriverSetup {

    public static WebDriver driver;
    public static final String BASE_URL = "https://demoqa.com/";
    private static final String BROWSER = "edge"; // Altere para "edge" ou "chrome" para usar o Edge

    /**
     * PONTO DE INICIALIZAÇÃO E CONFIGURAÇÃO DO DRIVER
     */
    @Before
    public void setup() {
        if (BROWSER.equalsIgnoreCase("edge")) {
//            WebDriverManager.edgedriver().setup();
            System.setProperty("webdriver.edge.driver", "C:\\Users\\joaoc\\Drivers\\edgedriver_win64\\msedgedriver.exe");
            driver = new EdgeDriver();
        } else { // Padrão para Chrome
//          WebDriverManager.chromedriver().setup();
//          System.setProperty("webdriver.chrome.driver", "/caminho/para/o/seu/chromedriver.exe");
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}