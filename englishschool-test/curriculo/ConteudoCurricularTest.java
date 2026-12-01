package englishschool.curriculo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConteudoCurricularTest {

    @Test
    void deveMontarArvoreCurricularDoLivroEContarItens() {
        UnidadeCurricular livro = new UnidadeCurricular("Livro", "Book 1 - Foundation");
        UnidadeCurricular warmUp = new UnidadeCurricular("Lição", "Warm Up", 0);
        UnidadeCurricular licao1 = new UnidadeCurricular("Lição", "Lesson 1 - Greetings", 1);
        UnidadeCurricular parte1 = new UnidadeCurricular("Parte", "Part 1");

        ItemLicao flashcard = new ItemLicao("1.1.01", "Good morning", 1, TipoItemLicao.FLASHCARD, "Good morning");
        flashcard.setTraducaoPt("Bom dia");
        ItemLicao drilling = new ItemLicao("1.1.02", "Greeting dialogue", 1, TipoItemLicao.DRILLING, "How are you today");
        ItemLicao warmUpItem = new ItemLicao("0.1.01", "Alphabet check", 0, TipoItemLicao.QUESTAO_FALADA, "A B C");

        warmUp.addConteudo(warmUpItem);
        parte1.addConteudo(flashcard);
        parte1.addConteudo(drilling);
        licao1.addConteudo(parte1);
        livro.addConteudo(warmUp);
        livro.addConteudo(licao1);

        assertEquals(3, livro.contarItens());
        assertEquals(2, licao1.contarItens());
        assertEquals("Bom dia", flashcard.getTraducaoPt());
        assertEquals(
                "Livro: Book 1 - Foundation\n" +
                        "Lição: Warm Up\n" +
                        "Item [0.1.01] (QuestaoFalada): Alphabet check\n" +
                        "Lição: Lesson 1 - Greetings\n" +
                        "Parte: Part 1\n" +
                        "Item [1.1.01] (Flashcard): Good morning\n" +
                        "Item [1.1.02] (Drilling): Greeting dialogue\n",
                livro.getConteudo()
        );
    }

    @Test
    void naoDevePermitirConteudoOuItemInvalido() {
        UnidadeCurricular livro = new UnidadeCurricular("Livro", "Book 1");
        assertThrows(IllegalArgumentException.class, () -> livro.addConteudo(null));
        assertThrows(IllegalArgumentException.class, () -> new UnidadeCurricular(" ", "Desc"));
        assertThrows(IllegalArgumentException.class, () -> new UnidadeCurricular("Lição", "Desc", -1));
        assertThrows(IllegalArgumentException.class, () ->
                new ItemLicao(" ", "Desc", 1, TipoItemLicao.FLASHCARD, "Hello"));
        assertThrows(IllegalArgumentException.class, () ->
                new ItemLicao("1.1", "Desc", -1, TipoItemLicao.FLASHCARD, "Hello"));
        assertThrows(IllegalArgumentException.class, () ->
                new ItemLicao("1.1", "Desc", 1, null, "Hello"));
        assertThrows(IllegalArgumentException.class, () ->
                new ItemLicao("1.1", "Desc", 1, TipoItemLicao.FLASHCARD, " "));
    }
}
