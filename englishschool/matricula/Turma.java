package englishschool.matricula;

import englishschool.curriculo.UnidadeCurricular;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;

/**
 * Turma da escola: mantém livro atribuído, ponteiro de lição atual, provas e notifica alunos ativos (Observer).
 */
@SuppressWarnings("deprecation")
public class Turma extends Observable {

    private final String nome;
    private final String professor;
    private final UnidadeCurricular livro;
    private int licaoAtual;
    private boolean arquivada;
    private final List<Prova> provas;

    public Turma(String nome, String professor, UnidadeCurricular livro) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da turma obrigatório");
        }
        if (professor == null || professor.isBlank()) {
            throw new IllegalArgumentException("Professor obrigatório");
        }
        if (livro == null) {
            throw new IllegalArgumentException("Livro obrigatório");
        }
        this.nome = nome;
        this.professor = professor;
        this.livro = livro;
        this.licaoAtual = 0;
        this.arquivada = false;
        this.provas = new ArrayList<>();
    }

    public void avancarLicao(int novaLicao) {
        if (arquivada) {
            throw new IllegalStateException("Turma arquivada não permite avançar lição");
        }
        if (novaLicao < 0) {
            throw new IllegalArgumentException("Número da lição inválido");
        }
        this.licaoAtual = novaLicao;
        setChanged();
        notifyObservers("Lição " + novaLicao + " liberada na turma " + nome);
    }

    public void adicionarProva(Prova prova) {
        if (prova == null) {
            throw new IllegalArgumentException("Prova obrigatória");
        }
        if (arquivada) {
            throw new IllegalStateException("Turma arquivada não permite adicionar prova");
        }
        if (!provas.contains(prova)) {
            provas.add(prova);
        }
    }

    public void publicarProva(Prova prova) {
        if (prova == null) {
            throw new IllegalArgumentException("Prova obrigatória");
        }
        if (arquivada) {
            throw new IllegalStateException("Turma arquivada não permite publicar prova");
        }
        prova.publicar();
        if (!provas.contains(prova)) {
            provas.add(prova);
        }
        setChanged();
        notifyObservers("Prova '" + prova.getTitulo() + "' publicada na turma " + nome);
    }

    public void arquivar() {
        this.arquivada = true;
    }

    public void restaurar() {
        this.arquivada = false;
    }

    public String getNome() {
        return nome;
    }

    public String getProfessor() {
        return professor;
    }

    public UnidadeCurricular getLivro() {
        return livro;
    }

    public int getLicaoAtual() {
        return licaoAtual;
    }

    public boolean isArquivada() {
        return arquivada;
    }

    public List<Prova> getProvas() {
        return Collections.unmodifiableList(provas);
    }

    public Double obterMediaProvasPublicadas(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno obrigatório");
        }
        double soma = 0.0;
        int quantidade = 0;
        for (Prova prova : provas) {
            if (prova.isPublicada()) {
                Double nota = prova.getNota(aluno);
                if (nota != null) {
                    soma += nota;
                    quantidade++;
                }
            }
        }
        return quantidade == 0 ? null : (soma / quantidade);
    }

    @Override
    public String toString() {
        return "Turma{" +
                "nome='" + nome + '\'' +
                ", licaoAtual=" + licaoAtual +
                '}';
    }
}
