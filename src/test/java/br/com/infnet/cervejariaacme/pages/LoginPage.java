package br.com.infnet.cervejariaacme.pages;

import br.com.infnet.cervejariaacme.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private static final String URL = "http://localhost:8091/";
    private static final String URL_NAO_LOGADO = "http://localhost:8091/dashboard";

    private final By user = By.id("email");
    private final By password = By.id("password");
    private final By btn  = By.id("submit");
    private final By error =  By.cssSelector("[data-test='error']");
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public LoginPage tentarAbrirNaoLogado(){
        driver.get(URL_NAO_LOGADO);
        return this;
    }


    public LoginPage abrir() {
        driver.get(URL);
        return this;
    }

    public LoginPage preencherUsuario(String mail) {
        type(user,mail);
        return this;
    }

    public LoginPage prencherSenha(String senha) {
        type(password,senha);
        return this;
    }
    public LoginPage aguardarMensagemDeError(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(error));
        return this;
    }
    public String getTextoErro(){
        return $(error).getText();
    }

    public LoginPage submeterEsperandoErro() {
        click(btn);
        return this;
    }

    public String getMensagemDeValidacao() {
        return $(user).getAttribute("validationMessage");
    }

    public DashboardPage logarComSucesso() {
        click(btn);
        //wait.until(ExpectedConditions.urlToBe("http://localhost:8091/"));
        return new DashboardPage(driver);
    }
}
