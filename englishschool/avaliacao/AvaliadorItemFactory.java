package englishschool.avaliacao;

import englishschool.curriculo.TipoItemLicao;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Fábrica de avaliadores de itens de lição (padrão Factory Method).
 */
public class AvaliadorItemFactory {

    public static IAvaliadorItem obterAvaliador(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Avaliador inexistente");
        }
        Class<?> classe;
        Object objeto;
        try {
            classe = Class.forName("englishschool.avaliacao.Avaliador" + tipo);
            Constructor<?> construtor = classe.getDeclaredConstructor();
            objeto = construtor.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Avaliador inexistente");
        }
        if (!(objeto instanceof IAvaliadorItem)) {
            throw new IllegalArgumentException("Avaliador inválido");
        }
        return (IAvaliadorItem) objeto;
    }

    public static IAvaliadorItem obterAvaliador(TipoItemLicao tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Avaliador inexistente");
        }
        return obterAvaliador(tipo.getNomeFabrica());
    }

    static double calcularSimilaridadePalavras(String textoReferencia, String resposta) {
        String refLimpa = textoReferencia.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9\\s]", " ").trim();
        String respLimpa = resposta.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9\\s]", " ").trim();
        if (refLimpa.isEmpty() || respLimpa.isEmpty()) {
            return 0.0;
        }
        String[] palavrasRef = refLimpa.split("\\s+");
        Set<String> palavrasResp = new HashSet<>(Arrays.asList(respLimpa.split("\\s+")));
        int acertos = 0;
        for (String palavra : palavrasRef) {
            if (palavrasResp.contains(palavra)) {
                acertos++;
            }
        }
        return Math.round(((double) acertos / palavrasRef.length) * 10000.0) / 100.0;
    }
}
