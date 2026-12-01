package englishschool.xp;

/**
 * Contexto do padrão Strategy para cálculo de XP de uma prática.
 */
public class CalculadoraXp {

    private final Double notaFinal;
    private final Double melhorNotaAnteriorDia;
    private final boolean primeiraConclusaoItem;

    public CalculadoraXp(Double notaFinal, Double melhorNotaAnteriorDia, boolean primeiraConclusaoItem) {
        this.notaFinal = notaFinal;
        this.melhorNotaAnteriorDia = melhorNotaAnteriorDia;
        this.primeiraConclusaoItem = primeiraConclusaoItem;
    }

    public int calcular(RegraXp regra) {
        if (regra == null) {
            throw new IllegalArgumentException("Regra de XP obrigatória");
        }
        return regra.calcular(notaFinal, melhorNotaAnteriorDia, primeiraConclusaoItem);
    }
}
