package englishschool.curriculo;

/**
 * Componente abstrato da árvore curricular Book -> Lesson -> LessonPart -> LessonItem (padrão Composite).
 */
public abstract class ConteudoCurricular {

    private String descricao;

    public ConteudoCurricular(String descricao) {
        setDescricao(descricao);
    }

    public String getDescricao() {
        return descricao;
    }

    public final void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição obrigatória");
        }
        this.descricao = descricao;
    }

    public abstract String getConteudo();

    public abstract int contarItens();
}
