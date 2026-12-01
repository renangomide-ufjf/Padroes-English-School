package englishschool.fachada;

import englishschool.avaliacao.ResultadoAvaliacao;
import englishschool.curriculo.ItemLicao;

/**
 * DTO imutável retornado pela fachada após o fluxo completo de prática de um item.
 */
public class ResultadoPratica {

    private final ItemLicao item;
    private final ResultadoAvaliacao avaliacao;
    private final int xpGanho;
    private final int xpTotalAluno;

    public ResultadoPratica(ItemLicao item, ResultadoAvaliacao avaliacao, int xpGanho, int xpTotalAluno) {
        this.item = item;
        this.avaliacao = avaliacao;
        this.xpGanho = xpGanho;
        this.xpTotalAluno = xpTotalAluno;
    }

    public ItemLicao getItem() {
        return item;
    }

    public ResultadoAvaliacao getAvaliacao() {
        return avaliacao;
    }

    public int getXpGanho() {
        return xpGanho;
    }

    public int getXpTotalAluno() {
        return xpTotalAluno;
    }
}
