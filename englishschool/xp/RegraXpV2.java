package englishschool.xp;

import englishschool.config.ParametrosEscola;

/**
 * Estratégia v2 de XP: concede XP base único na primeira conclusão do item + bônus diário de melhoria de nota.
 */
public class RegraXpV2 implements RegraXp {

    @Override
    public int calcular(Double notaFinal, Double melhorNotaAnteriorDia, boolean primeiraConclusaoItem) {
        int base = primeiraConclusaoItem ? ParametrosEscola.getInstance().getXpBaseItem() : 0;
        int bonus = RegraXpV1.calcularDeltaDiario(notaFinal, melhorNotaAnteriorDia);
        return base + bonus;
    }
}
