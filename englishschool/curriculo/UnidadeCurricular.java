package englishschool.curriculo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Nó composto da árvore curricular (Livro, Lição ou Parte de Lição).
 */
public class UnidadeCurricular extends ConteudoCurricular {

    private final String rotulo;
    private final Integer numeroLicao;
    private final List<ConteudoCurricular> conteudos;

    public UnidadeCurricular(String rotulo, String descricao) {
        this(rotulo, descricao, null);
    }

    public UnidadeCurricular(String rotulo, String descricao, Integer numeroLicao) {
        super(descricao);
        if (rotulo == null || rotulo.isBlank()) {
            throw new IllegalArgumentException("Rótulo obrigatório");
        }
        if (numeroLicao != null && numeroLicao < 0) {
            throw new IllegalArgumentException("Número da lição inválido");
        }
        this.rotulo = rotulo;
        this.numeroLicao = numeroLicao;
        this.conteudos = new ArrayList<>();
    }

    public void addConteudo(ConteudoCurricular conteudo) {
        if (conteudo == null) {
            throw new IllegalArgumentException("Conteúdo obrigatório");
        }
        this.conteudos.add(conteudo);
    }

    public List<ConteudoCurricular> getConteudos() {
        return Collections.unmodifiableList(conteudos);
    }

    public String getRotulo() {
        return rotulo;
    }

    public Integer getNumeroLicao() {
        return numeroLicao;
    }

    @Override
    public String getConteudo() {
        StringBuilder saida = new StringBuilder();
        saida.append(rotulo).append(": ").append(getDescricao()).append("\n");
        for (ConteudoCurricular conteudo : conteudos) {
            saida.append(conteudo.getConteudo());
        }
        return saida.toString();
    }

    @Override
    public int contarItens() {
        int total = 0;
        for (ConteudoCurricular conteudo : conteudos) {
            total += conteudo.contarItens();
        }
        return total;
    }
}
