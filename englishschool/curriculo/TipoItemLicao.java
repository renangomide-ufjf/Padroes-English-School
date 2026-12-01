package englishschool.curriculo;

/**
 * Tipos reais de itens de lição presentes nos livros da English's Cool.
 */
public enum TipoItemLicao {
    FLASHCARD("Flashcard"),
    DRILLING("Drilling"),
    QUESTAO_ESCRITA("QuestaoEscrita"),
    QUESTAO_FALADA("QuestaoFalada");

    private final String nomeFabrica;

    TipoItemLicao(String nomeFabrica) {
        this.nomeFabrica = nomeFabrica;
    }

    public String getNomeFabrica() {
        return nomeFabrica;
    }
}
