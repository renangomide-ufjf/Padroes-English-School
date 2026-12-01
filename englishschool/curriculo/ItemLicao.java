package englishschool.curriculo;

/**
 * Folha da árvore curricular representando um item praticável de lição (Flashcard, Drilling ou Questão).
 */
public class ItemLicao extends ConteudoCurricular {

    private final String codigoCard;
    private final int numeroLicao;
    private final TipoItemLicao tipo;
    private final String textoReferencia;
    private String traducaoPt;

    public ItemLicao(String codigoCard, String descricao, int numeroLicao, TipoItemLicao tipo, String textoReferencia) {
        super(descricao);
        if (codigoCard == null || codigoCard.isBlank()) {
            throw new IllegalArgumentException("Código do card obrigatório");
        }
        if (numeroLicao < 0) {
            throw new IllegalArgumentException("Número da lição inválido");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de item obrigatório");
        }
        if (textoReferencia == null || textoReferencia.isBlank()) {
            throw new IllegalArgumentException("Texto de referência obrigatório");
        }
        this.codigoCard = codigoCard;
        this.numeroLicao = numeroLicao;
        this.tipo = tipo;
        this.textoReferencia = textoReferencia;
    }

    public String getCodigoCard() {
        return codigoCard;
    }

    public int getNumeroLicao() {
        return numeroLicao;
    }

    public TipoItemLicao getTipo() {
        return tipo;
    }

    public String getTextoReferencia() {
        return textoReferencia;
    }

    public String getTraducaoPt() {
        return traducaoPt;
    }

    public void setTraducaoPt(String traducaoPt) {
        this.traducaoPt = traducaoPt;
    }

    @Override
    public String getConteudo() {
        return "Item [" + codigoCard + "] (" + tipo.getNomeFabrica() + "): " + getDescricao() + "\n";
    }

    @Override
    public int contarItens() {
        return 1;
    }
}
