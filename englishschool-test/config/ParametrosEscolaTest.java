package englishschool.config;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParametrosEscolaTest {

    @BeforeEach
    @AfterEach
    void restaurarPadroes() {
        ParametrosEscola.getInstance().restaurarPadroes();
    }

    @Test
    void deveGarantirInstanciaUnicaSingleton() {
        ParametrosEscola p1 = ParametrosEscola.getInstance();
        ParametrosEscola p2 = ParametrosEscola.getInstance();
        assertNotNull(p1);
        assertSame(p1, p2);
    }

    @Test
    void deveRetornarValoresPadraoDaEscola() {
        ParametrosEscola parametros = ParametrosEscola.getInstance();
        assertEquals("English's Cool", parametros.getNomeEscola());
        assertEquals(3, parametros.getLimiteTentativasOrais());
        assertEquals(70.0, parametros.getNotaTravaOral());
        assertEquals(2, parametros.getXpBaseItem());
        assertEquals(7.0, parametros.getNotaMinimaAprovacaoProva());
        assertEquals(20, parametros.getLicoesMinimasParaConclusao());
    }

    @Test
    void deveAtualizarERestaurarParametros() {
        ParametrosEscola parametros = ParametrosEscola.getInstance();
        parametros.setNomeEscola("English's Cool Centro");
        parametros.setLimiteTentativasOrais(5);
        parametros.setNotaTravaOral(80.0);
        parametros.setXpBaseItem(4);
        parametros.setNotaMinimaAprovacaoProva(8.0);
        parametros.setLicoesMinimasParaConclusao(15);

        assertEquals("English's Cool Centro", ParametrosEscola.getInstance().getNomeEscola());
        assertEquals(5, ParametrosEscola.getInstance().getLimiteTentativasOrais());
        assertEquals(80.0, ParametrosEscola.getInstance().getNotaTravaOral());
        assertEquals(4, ParametrosEscola.getInstance().getXpBaseItem());
        assertEquals(8.0, ParametrosEscola.getInstance().getNotaMinimaAprovacaoProva());
        assertEquals(15, ParametrosEscola.getInstance().getLicoesMinimasParaConclusao());

        parametros.restaurarPadroes();
        assertEquals("English's Cool", parametros.getNomeEscola());
        assertEquals(3, parametros.getLimiteTentativasOrais());
    }

    @Test
    void naoDeveAceitarParametrosInvalidos() {
        ParametrosEscola parametros = ParametrosEscola.getInstance();
        assertThrows(IllegalArgumentException.class, () -> parametros.setNomeEscola(" "));
        assertThrows(IllegalArgumentException.class, () -> parametros.setLimiteTentativasOrais(0));
        assertThrows(IllegalArgumentException.class, () -> parametros.setNotaTravaOral(101.0));
        assertThrows(IllegalArgumentException.class, () -> parametros.setXpBaseItem(-1));
        assertThrows(IllegalArgumentException.class, () -> parametros.setNotaMinimaAprovacaoProva(11.0));
        assertThrows(IllegalArgumentException.class, () -> parametros.setLicoesMinimasParaConclusao(-1));
    }
}
