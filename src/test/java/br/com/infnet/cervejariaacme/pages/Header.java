package br.com.infnet.cervejariaacme.pages;

import br.com.infnet.cervejariaacme.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Header extends BasePage {
    By logoutButton = By.id("logout");
    public Header(WebDriver driver) {
        super(driver);
    }

    public void deslogar() {
        $(logoutButton).click();
        wait.until(ExpectedConditions.urlToBe("http://localhost:8091/login"));
    }
}
