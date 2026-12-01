package englishschool.avaliacao;

import englishschool.curriculo.ItemLicao;

/**
 * Avaliador para questões escritas com suporte a modo degradado (sem penalidade quando a IA falha).
 */
public class AvaliadorQuestaoEscrita implements IAvaliadorItem {

    private boolean modoDegradado = false;

    public boolean isModoDegradado() {
        return modoDegradado;
    }

    public void setModoDegradado(boolean modoDegradado) {
        this.modoDegradado = modoDegradado;
    }

    @Override
    public ResultadoAvaliacao avaliar(ItemLicao item, String resposta, int tentativasAnteriores) {
        if (item == null) {
            throw new IllegalArgumentException("Item obrigatório");
        }
        if (resposta == null || resposta.isBlank()) {
            throw new IllegalArgumentException("Resposta escrita obrigatória");
        }
        if (modoDegradado) {
            return new ResultadoAvaliacao(
                    null,
                    true,
                    false,
                    "Avaliação por IA indisponível; prática registrada sem penalidade de nota."
            );
        }
        double nota = AvaliadorItemFactory.calcularSimilaridadePalavras(item.getTextoReferencia(), resposta);
        String feedback = nota >= 70.0
                ? "Resposta escrita aprovada pela rubrica."
                : "Resposta escrita precisa de revisão.";
        return new ResultadoAvaliacao(nota, false, false, feedback);
    }

    @Override
    public String getTipoAvaliador() {
        return "QuestaoEscrita";
    }
}
