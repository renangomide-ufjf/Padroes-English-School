package englishschool.config;

/**
 * Parâmetros globais da plataforma English's Cool (padrão Singleton).
 */
public class ParametrosEscola {

    private static final String NOME_ESCOLA_PADRAO = "English's Cool";
    private static final int LIMITE_TENTATIVAS_ORAIS_PADRAO = 3;
    private static final double NOTA_TRAVA_ORAL_PADRAO = 70.0;
    private static final int XP_BASE_ITEM_PADRAO = 2;
    private static final double NOTA_MINIMA_APROVACAO_PROVA_PADRAO = 7.0;
    private static final int LICOES_MINIMAS_CONCLUSAO_PADRAO = 20;

    private static final ParametrosEscola instance = new ParametrosEscola();

    private String nomeEscola;
    private int limiteTentativasOrais;
    private double notaTravaOral;
    private int xpBaseItem;
    private double notaMinimaAprovacaoProva;
    private int licoesMinimasParaConclusao;

    private ParametrosEscola() {
        restaurarPadroes();
    }

    public static ParametrosEscola getInstance() {
        return instance;
    }

    public final void restaurarPadroes() {
        this.nomeEscola = NOME_ESCOLA_PADRAO;
        this.limiteTentativasOrais = LIMITE_TENTATIVAS_ORAIS_PADRAO;
        this.notaTravaOral = NOTA_TRAVA_ORAL_PADRAO;
        this.xpBaseItem = XP_BASE_ITEM_PADRAO;
        this.notaMinimaAprovacaoProva = NOTA_MINIMA_APROVACAO_PROVA_PADRAO;
        this.licoesMinimasParaConclusao = LICOES_MINIMAS_CONCLUSAO_PADRAO;
    }

    public String getNomeEscola() {
        return nomeEscola;
    }

    public void setNomeEscola(String nomeEscola) {
        if (nomeEscola == null || nomeEscola.isBlank()) {
            throw new IllegalArgumentException("Nome da escola inválido");
        }
        this.nomeEscola = nomeEscola;
    }

    public int getLimiteTentativasOrais() {
        return limiteTentativasOrais;
    }

    public void setLimiteTentativasOrais(int limiteTentativasOrais) {
        if (limiteTentativasOrais <= 0) {
            throw new IllegalArgumentException("Limite de tentativas orais inválido");
        }
        this.limiteTentativasOrais = limiteTentativasOrais;
    }

    public double getNotaTravaOral() {
        return notaTravaOral;
    }

    public void setNotaTravaOral(double notaTravaOral) {
        if (notaTravaOral < 0.0 || notaTravaOral > 100.0) {
            throw new IllegalArgumentException("Nota de trava oral inválida");
        }
        this.notaTravaOral = notaTravaOral;
    }

    public int getXpBaseItem() {
        return xpBaseItem;
    }

    public void setXpBaseItem(int xpBaseItem) {
        if (xpBaseItem < 0) {
            throw new IllegalArgumentException("XP base inválido");
        }
        this.xpBaseItem = xpBaseItem;
    }

    public double getNotaMinimaAprovacaoProva() {
        return notaMinimaAprovacaoProva;
    }

    public void setNotaMinimaAprovacaoProva(double notaMinimaAprovacaoProva) {
        if (notaMinimaAprovacaoProva < 0.0 || notaMinimaAprovacaoProva > 10.0) {
            throw new IllegalArgumentException("Nota mínima de aprovação inválida");
        }
        this.notaMinimaAprovacaoProva = notaMinimaAprovacaoProva;
    }

    public int getLicoesMinimasParaConclusao() {
        return licoesMinimasParaConclusao;
    }

    public void setLicoesMinimasParaConclusao(int licoesMinimasParaConclusao) {
        if (licoesMinimasParaConclusao < 0) {
            throw new IllegalArgumentException("Quantidade mínima de lições inválida");
        }
        this.licoesMinimasParaConclusao = licoesMinimasParaConclusao;
    }
}
