package englishschool.xp;

/**
 * Estratégia de cálculo de XP (padrão Strategy).
 */
public interface RegraXp {

    int calcular(Double notaFinal, Double melhorNotaAnteriorDia, boolean primeiraConclusaoItem);
}
