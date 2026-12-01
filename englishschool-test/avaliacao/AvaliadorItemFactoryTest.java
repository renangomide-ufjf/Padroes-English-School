package englishschool.avaliacao;

import englishschool.config.ParametrosEscola;
import englishschool.curriculo.ItemLicao;
import englishschool.curriculo.TipoItemLicao;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AvaliadorItemFactoryTest {

    @BeforeEach
    @AfterEach
    void restaurarPadroes() {
        ParametrosEscola.getInstance().restaurarPadroes();
    }

    @Test
    void deveRetornarExcecaoParaAvaliadorInexistente() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> AvaliadorItemFactory.obterAvaliador("Inexistente")
        );
        assertEquals("Avaliador inexistente", erro.getMessage());
        assertThrows(IllegalArgumentException.class, () -> AvaliadorItemFactory.obterAvaliador((TipoItemLicao) null));
        assertThrows(IllegalArgumentException.class, () -> AvaliadorItemFactory.obterAvaliador(" "));
    }

    @Test
    void deveRetornarExcecaoParaAvaliadorInvalido() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> AvaliadorItemFactory.obterAvaliador("Invalido")
        );
        assertEquals("Avaliador inválido", erro.getMessage());
    }

    @Test
    void deveAvaliarFlashcardEDrillingSemNotaNumerica() {
        ItemLicao flashcard = new ItemLicao("1.1.01", "Greeting", 1, TipoItemLicao.FLASHCARD, "Good morning");
        ItemLicao drilling = new ItemLicao("1.1.02", "Dialogue", 1, TipoItemLicao.DRILLING, "How are you");

        IAvaliadorItem avFlashcard = AvaliadorItemFactory.obterAvaliador(TipoItemLicao.FLASHCARD);
        IAvaliadorItem avDrilling = AvaliadorItemFactory.obterAvaliador(TipoItemLicao.DRILLING);

        ResultadoAvaliacao resFlashcard = avFlashcard.avaliar(flashcard, null, 0);
        ResultadoAvaliacao resDrilling = avDrilling.avaliar(drilling, "", 0);

        assertEquals("Flashcard", avFlashcard.getTipoAvaliador());
        assertNull(resFlashcard.getNotaFinal());
        assertFalse(resFlashcard.isAvaliadaComNota());
        assertFalse(resFlashcard.isDegradada());

        assertEquals("Drilling", avDrilling.getTipoAvaliador());
        assertNull(resDrilling.getNotaFinal());
        assertFalse(resDrilling.isAvaliadaComNota());
    }

    @Test
    void deveAvaliarQuestaoEscritaNormalEDegradada() {
        ItemLicao escrita = new ItemLicao(
                "2.1.01",
                "Answer in English",
                2,
                TipoItemLicao.QUESTAO_ESCRITA,
                "I live in Brazil"
        );
        AvaliadorQuestaoEscrita avaliador =
                (AvaliadorQuestaoEscrita) AvaliadorItemFactory.obterAvaliador("QuestaoEscrita");

        ResultadoAvaliacao perfeita = avaliador.avaliar(escrita, "I live in Brazil!", 0);
        assertEquals(100.0, perfeita.getNotaFinal(), 0.01);
        assertTrue(perfeita.isAvaliadaComNota());
        assertFalse(perfeita.isDegradada());

        ResultadoAvaliacao parcial = avaliador.avaliar(escrita, "I live", 0);
        assertEquals(50.0, parcial.getNotaFinal(), 0.01);

        avaliador.setModoDegradado(true);
        ResultadoAvaliacao degradada = avaliador.avaliar(escrita, "Any answer", 0);
        assertTrue(degradada.isDegradada());
        assertNull(degradada.getNotaFinal());
        assertFalse(degradada.isAvaliadaComNota());
    }

    @Test
    void deveAvaliarQuestaoFaladaComTravaELimiteDeTentativas() {
        ItemLicao falada = new ItemLicao(
                "3.1.01",
                "Speak about your routine",
                3,
                TipoItemLicao.QUESTAO_FALADA,
                "I wake up early every day"
        );
        IAvaliadorItem avaliador = AvaliadorItemFactory.obterAvaliador(TipoItemLicao.QUESTAO_FALADA);

        ResultadoAvaliacao baixa = avaliador.avaliar(falada, "I wake up", 0);
        assertEquals(50.0, baixa.getNotaFinal(), 0.01);
        assertFalse(baixa.isTravaAtivada());

        ResultadoAvaliacao aprovada = avaliador.avaliar(falada, "I wake up early every day", 2);
        assertEquals(100.0, aprovada.getNotaFinal(), 0.01);
        assertTrue(aprovada.isTravaAtivada());

        IllegalStateException limite = assertThrows(
                IllegalStateException.class,
                () -> avaliador.avaliar(falada, "I wake up early every day", 3)
        );
        assertEquals("Limite de tentativas orais esgotado", limite.getMessage());
    }
}
