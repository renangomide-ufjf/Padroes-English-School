package englishschool.avaliacao;

/**
 * Resultado da avaliação de um item de lição.
 * Nota nula representa prática sem atribuição numérica (ex.: flashcard, drilling ou fallback degradado), nunca zero.
 */
public class ResultadoAvaliacao {

    private final Double notaFinal;
    private final boolean degradada;
    private final boolean travaAtivada;
    private final String feedback;

    public ResultadoAvaliacao(Double notaFinal, boolean degradada, boolean travaAtivada, String feedback) {
        this.notaFinal = notaFinal;
        this.degradada = degradada;
        this.travaAtivada = travaAtivada;
        this.feedback = feedback;
    }

    public Double getNotaFinal() {
        return notaFinal;
    }

    public boolean isDegradada() {
        return degradada;
    }

    public boolean isTravaAtivada() {
        return travaAtivada;
    }

    public String getFeedback() {
        return feedback;
    }

    public boolean isAvaliadaComNota() {
        return notaFinal != null;
    }
}
