package br.com.infnet.projectobjectmodel.test;

import br.com.infnet.projectobjectmodel.core.BaseTest;
import br.com.infnet.projectobjectmodel.pagesWiki.HomePage;
import br.com.infnet.projectobjectmodel.pagesWiki.ResultadoBuscaPage;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HomePageTest extends BaseTest {
    @Test
    public void deveBuscarLHCNAWIKI() throws InterruptedException {
        ResultadoBuscaPage result = new HomePage(driver).abrir()
                .buscarPor("LHC");
        Thread.sleep(2000);
        assertThat(result.getTituloPrincipal(), containsString("Grande Colisor de Hádrons"));

    }
}
