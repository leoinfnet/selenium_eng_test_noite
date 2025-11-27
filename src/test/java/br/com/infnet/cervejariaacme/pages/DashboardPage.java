package br.com.infnet.cervejariaacme.pages;

import br.com.infnet.cervejariaacme.core.BasePage;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private final Header header;
    public DashboardPage(WebDriver driver) {
        super(driver);
        header = new Header(driver);
    }
    public Header getHeader(){ return this.header;}
}
