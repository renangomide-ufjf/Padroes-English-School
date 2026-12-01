package englishschool.avaliacao;

import englishschool.curriculo.ItemLicao;

/**
 * Contrato comum dos avaliadores de itens de lição criados pelo Factory Method.
 */
public interface IAvaliadorItem {

    ResultadoAvaliacao avaliar(ItemLicao item, String resposta, int tentativasAnteriores);

    String getTipoAvaliador();
}
