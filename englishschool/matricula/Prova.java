package englishschool.matricula;

import java.util.HashMap;
import java.util.Map;

/**
 * Avaliação formal aplicada em uma turma, separada das notas de prática e do XP.
 */
public class Prova {

    private final String titulo;
    private boolean publicada;
    private final Map<Aluno, Double> notas;

    public Prova(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título da prova obrigatório");
        }
        this.titulo = titulo;
        this.publicada = false;
        this.notas = new HashMap<>();
    }

    public void lancarNota(Aluno aluno, double nota) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno obrigatório");
        }
        if (!Double.isFinite(nota) || nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException("Nota da prova deve estar entre 0 e 10");
        }
        this.notas.put(aluno, nota);
    }

    public void publicar() {
        this.publicada = true;
    }

    public boolean isPublicada() {
        return publicada;
    }

    public Double getNota(Aluno aluno) {
        return notas.get(aluno);
    }

    public String getTitulo() {
        return titulo;
    }
}
