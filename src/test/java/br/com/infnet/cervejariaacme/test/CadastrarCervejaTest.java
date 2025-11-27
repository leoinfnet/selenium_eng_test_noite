package br.com.infnet.cervejariaacme.test;

import br.com.infnet.cervejariaacme.core.BaseTest;
import br.com.infnet.cervejariaacme.pages.CadastrarCervejaPage;
import br.com.infnet.cervejariaacme.pages.DashboardPage;
import br.com.infnet.cervejariaacme.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class CadastrarCervejaTest extends BaseTest {
    @Test
    public void cadastrarCerveja() throws InterruptedException {
        logar();
        new CadastrarCervejaPage(driver).abrir()
                .prencherNome("Imperial Pils")
                .selecionarEstiloPorTexto("Pilsner")
                .selecionarMarcaPorText("Paulaner")
                .marcarLupuloPorNome("Saaz")
                .marcarLupuloPorNome("Citra")
                .clicarAdicionar();
    }

    private void logar() {
        DashboardPage dashboard = new LoginPage(driver).abrir().preencherUsuario(   "administrador@acme.com").prencherSenha("123456")
                .logarComSucesso();
    }
}
