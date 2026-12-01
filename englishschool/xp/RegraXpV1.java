package englishschool.xp;

/**
 * Estratégia v1 de XP: delta diário com base na faixa de nota da atividade.
 */
public class RegraXpV1 implements RegraXp {

    public static int pontuacaoPorFaixa(double nota) {
        if (!Double.isFinite(nota) || nota < 0.0 || nota > 100.0) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 100");
        }
        if (nota < 50.0) {
            return 2;
        }
        if (nota < 70.0) {
            return 5;
        }
        if (nota < 85.0) {
            return 8;
        }
        if (nota < 95.0) {
            return 10;
        }
        return 12;
    }

    public static int calcularDeltaDiario(Double notaFinal, Double melhorNotaAnteriorDia) {
        if (notaFinal == null) {
            return 0;
        }
        int novaPontuacao = pontuacaoPorFaixa(notaFinal);
        int pontuacaoAnterior = (melhorNotaAnteriorDia == null) ? 0 : pontuacaoPorFaixa(melhorNotaAnteriorDia);
        return Math.max(novaPontuacao - pontuacaoAnterior, 0);
    }

    @Override
    public int calcular(Double notaFinal, Double melhorNotaAnteriorDia, boolean primeiraConclusaoItem) {
        return calcularDeltaDiario(notaFinal, melhorNotaAnteriorDia);
    }
}
