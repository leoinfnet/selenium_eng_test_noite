package br.com.infnet.cervejariaacme.test;

import br.com.infnet.cervejariaacme.core.BaseTest;
import br.com.infnet.cervejariaacme.pages.DashboardPage;
import br.com.infnet.cervejariaacme.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LoginTest extends BaseTest {
    @Test
    public void naoPodeAcessar(){
        LoginPage loginPage = new LoginPage(driver).tentarAbrirNaoLogado();
        assertThat(driver.getCurrentUrl(),containsString("/login"));
    }
    @ParameterizedTest
    @CsvSource({
            "invasor1@teste.com, senhaErrada",
            "adminFake@teste.com, 123123",
            "administrador@acme1.com, 123456"
    })
    public void loginErrado(String usuario, String senha) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver).abrir()
                .preencherUsuario(usuario).prencherSenha(senha)
                .submeterEsperandoErro();

        //String textoErro = loginPage.getTextoErro();
        assertThat(driver.getCurrentUrl(),containsString("/login"));
        //assertThat(textoErro, equalTo("Usuário ou senha Inválidas") );

    }
    @ParameterizedTest
    @CsvSource({
            "invasor1@teste.com, senhaErrada",
            "adminFake@teste.com, 123123",
            "administrador@acme1.com, 123456"
    })
    public void loginErradoComEmailInvalido(String usuario, String senha) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver).abrir().preencherUsuario(usuario).prencherSenha(senha)
                .submeterEsperandoErro();
        String msg = loginPage.getMensagemDeValidacao();
        assertThat(driver.getCurrentUrl(),containsString("/login"));
        assertThat(msg, containsString("@"));
    }
    @ParameterizedTest
    @CsvSource({
            "administrador@acme.com, 123456",
    })
    public void deveLogarEDeslogar (String usuario, String senha) throws InterruptedException {
       DashboardPage dashboard = new LoginPage(driver).abrir().preencherUsuario(usuario).prencherSenha(senha)
                .logarComSucesso();
       assertThat(driver.getCurrentUrl(),not(containsString("/login")));
       dashboard.getHeader().deslogar();
       assertThat(driver.getCurrentUrl(),containsString("/login"));
    }


}
