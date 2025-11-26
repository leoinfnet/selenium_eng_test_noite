package br.com.infnet.selenium.selectors;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HelloSelectors {
    private WebDriver driver;
    @BeforeAll
    public static void configurarDriver() {
        WebDriverManager.chromedriver().setup();
    }
    @BeforeEach
    public void abrirNavegador() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    void hello_world() throws InterruptedException {
        driver.get("https://pt.wikipedia.org/wiki/Selenium");
        Thread.sleep(500);
        //By ID
        WebElement campoBusca = driver.findElement(By.id("searchInput"));

        // By Name
        WebElement search = driver.findElement(By.name("search"));

        WebElement infobox = driver.findElement(By.className("infobox"));



        //
        // ─────────────────────────────────────
        // 2. TagName — pega elementos pelo tipo HTML
        // ─────────────────────────────────────
        //

        List<WebElement> todosOsParagrafos = driver.findElements(By.tagName("p"));
        List<WebElement> todosOsLinks = driver.findElements(By.tagName("a"));
        List<WebElement> h2 = driver.findElements(By.tagName("h2"));
        assertThat(todosOsLinks.size(), greaterThan(10));

        //
        // ─────────────────────────────────────
        // 3. Links — texto completo ou parcial
        // ─────────────────────────────────────
        //

        WebElement doar = driver.findElement(By.linkText("Doar"));
        WebElement partial = driver.findElement(By.partialLinkText("Criar"));

        // ─────────────────────────────────────
        // 4. CSS SELECTORS — o canivete suíço
        // ─────────────────────────────────────
        //
         // Por Id
        WebElement tituloCss = driver.findElement(By.cssSelector("#firstHeading"));
        //Por Classe
        WebElement infoCSS = driver.findElement(By.cssSelector(".infobox"));
        //Tag + Classe
        WebElement tabelaCSS = driver.findElement(By.cssSelector("table.infobox"));

        //Descendente
        By.cssSelector(".infobox th");

        By.cssSelector("ul > li");

        By.cssSelector("a[class='mw-jump-link']");

        By.cssSelector("a[href^='en']");


        //
        // ─────────────────────────────────────
        // 4. XPATH
        // ────
        WebElement tituloComH1 = driver.findElement(By.xpath("//h1"));
        WebElement campoComBuscaViaXPath = driver.findElement(By.xpath("//input[@id='searchInput']"));
        driver.findElement(By.xpath("//span[text()='História']"));

    }
    @AfterEach
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
