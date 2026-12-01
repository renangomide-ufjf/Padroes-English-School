package englishschool.avaliacao;

import englishschool.curriculo.ItemLicao;

/**
 * Avaliador para itens do tipo Flashcard (conclusão sem nota numérica).
 */
public class AvaliadorFlashcard implements IAvaliadorItem {

    @Override
    public ResultadoAvaliacao avaliar(ItemLicao item, String resposta, int tentativasAnteriores) {
        if (item == null) {
            throw new IllegalArgumentException("Item obrigatório");
        }
        return new ResultadoAvaliacao(null, false, false, "Flashcard praticado com sucesso.");
    }

    @Override
    public String getTipoAvaliador() {
        return "Flashcard";
    }
}
