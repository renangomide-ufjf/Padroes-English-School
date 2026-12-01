package englishschool.avaliacao;

import englishschool.config.ParametrosEscola;
import englishschool.curriculo.ItemLicao;

/**
 * Avaliador para questões faladas com controle de tentativas máximas e trava por nota mínima.
 */
public class AvaliadorQuestaoFalada implements IAvaliadorItem {

    @Override
    public ResultadoAvaliacao avaliar(ItemLicao item, String resposta, int tentativasAnteriores) {
        if (item == null) {
            throw new IllegalArgumentException("Item obrigatório");
        }
        if (tentativasAnteriores < 0) {
            throw new IllegalArgumentException("Tentativas anteriores inválidas");
        }
        ParametrosEscola parametros = ParametrosEscola.getInstance();
        if (tentativasAnteriores >= parametros.getLimiteTentativasOrais()) {
            throw new IllegalStateException("Limite de tentativas orais esgotado");
        }
        if (resposta == null || resposta.isBlank()) {
            throw new IllegalArgumentException("Transcrição de fala obrigatória");
        }
        double nota = AvaliadorItemFactory.calcularSimilaridadePalavras(item.getTextoReferencia(), resposta);
        boolean trava = nota >= parametros.getNotaTravaOral();
        String feedback = trava
                ? "Excelente pronúncia! Questão concluída."
                : "Continue praticando a pronúncia.";
        return new ResultadoAvaliacao(nota, false, trava, feedback);
    }

    @Override
    public String getTipoAvaliador() {
        return "QuestaoFalada";
    }
}
