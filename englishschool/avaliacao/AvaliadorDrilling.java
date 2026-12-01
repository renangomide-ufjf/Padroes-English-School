package englishschool.avaliacao;

import englishschool.curriculo.ItemLicao;

/**
 * Avaliador para itens do tipo Drilling (prática guiada sem nota numérica).
 */
public class AvaliadorDrilling implements IAvaliadorItem {

    @Override
    public ResultadoAvaliacao avaliar(ItemLicao item, String resposta, int tentativasAnteriores) {
        if (item == null) {
            throw new IllegalArgumentException("Item obrigatório");
        }
        return new ResultadoAvaliacao(null, false, false, "Drilling concluído com sucesso.");
    }

    @Override
    public String getTipoAvaliador() {
        return "Drilling";
    }
}
