package br.com.infnet.cervejariaacme.pages;

import br.com.infnet.cervejariaacme.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CadastrarCervejaPage extends BasePage {
    private static final String URL = "http://localhost:8091/cervejas/adicionarForm";

    private final By campoNome      = By.id("nomeCerveja");
    private final By selectEstilo   = By.id("estiloCerveja");
    private final By selectMarca    = By.id("marcaCerveja");
    private final By checkLupulos   = By.cssSelector("input.form-check-input[name='lupulos']");
    private final By botaoAdicionar = By.cssSelector("button[type='submit']");
    public CadastrarCervejaPage(WebDriver driver) {
        super(driver);
    }

    public CadastrarCervejaPage abrir() {
        driver.get(URL);
        return this;
    }

    public CadastrarCervejaPage prencherNome(String nome) {
        type(campoNome, nome);
        return this;
    }

    public CadastrarCervejaPage selecionarEstiloPorTexto(String estilo) {
        WebElement combo = $(selectEstilo);
        new Select(combo).selectByVisibleText(estilo);
        return this;
    }

    public CadastrarCervejaPage selecionarMarcaPorText(String marca) {
        WebElement combo = $(selectMarca);
        new Select(combo).selectByVisibleText(marca);
        return this;
    }
    public CadastrarCervejaPage selecionarMarcaPorValue(String value) {
        WebElement combo = $(selectMarca);
        //new Select(combo).selectByIndex(2);
        new Select(combo).selectByValue(value);
        return this;
    }


    public CadastrarCervejaPage marcarLupuloPorNome(String nomeLupulo) {
        WebElement label = $(By.xpath("//div[@class='form-check form-switch']" +
                "//label[normalize-space()='" + nomeLupulo + "']"));
        WebElement checkbox = label.findElement(By.xpath("./preceding-sibling::input"));
        if(!checkbox.isSelected()) {
            checkbox.click();
        }
        return this;
    }
    public CadastrarCervejaPage desMarcarLupuloPorNome(String nomeLupulo) {
        WebElement label = $(By.xpath("//div[@class='form-check form-switch']" +
                "//label[normalize-space()='" + nomeLupulo + "']"));
        WebElement checkbox = label.findElement(By.xpath("./preceding-sibling::input"));
        if(checkbox.isSelected()) {
            checkbox.click();
        }
        return this;
    }

    public void clicarAdicionar() throws InterruptedException {
        Thread.sleep(2000);
        click(botaoAdicionar);
    }
}
