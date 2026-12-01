package englishschool.matricula;

import englishschool.avaliacao.ResultadoAvaliacao;
import englishschool.curriculo.ItemLicao;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Observable;
import java.util.Set;

/**
 * Matrícula temporal do aluno em uma turma: protagoniza o padrão State e atua como Observable
 * ao notificar o aluno sobre mudanças de estado (espelhando ClassStudent.left_at + frozen_lesson_number).
 */
@SuppressWarnings("deprecation")
public class MatriculaTurma extends Observable {

    private final Aluno aluno;
    private final Turma turma;
    private MatriculaEstado estado;
    private Integer licaoCongelada;
    private final Map<String, Integer> tentativasPorItem;
    private final Map<String, Double> melhorNotaDiaPorItem;
    private final Set<String> itensConcluidos;
    private final Set<String> itensTravados;

    public MatriculaTurma(Aluno aluno, Turma turma) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno obrigatório");
        }
        if (turma == null) {
            throw new IllegalArgumentException("Turma obrigatória");
        }
        this.aluno = aluno;
        this.turma = turma;
        this.estado = MatriculaEstadoPendente.getInstance();
        this.tentativasPorItem = new HashMap<>();
        this.melhorNotaDiaPorItem = new HashMap<>();
        this.itensConcluidos = new HashSet<>();
        this.itensTravados = new HashSet<>();
        this.addObserver(aluno);
    }

    public void setEstado(MatriculaEstado estado) {
        if (estado == null) {
            throw new IllegalArgumentException("Estado obrigatório");
        }
        this.estado = estado;
        setChanged();
        notifyObservers("Matrícula na turma " + turma.getNome() + " alterada para: " + estado.getEstado());
    }

    public boolean ativar() {
        return estado.ativar(this);
    }

    public boolean congelar() {
        return estado.congelar(this);
    }

    public boolean reativar() {
        return estado.reativar(this);
    }

    public boolean concluir() {
        return estado.concluir(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public MatriculaEstado getEstado() {
        return estado;
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    void registrarCongelamento(int licao) {
        this.licaoCongelada = licao;
    }

    void limparCongelamento() {
        this.licaoCongelada = null;
    }

    void inscreverObservadorNaTurma() {
        this.turma.addObserver(this.aluno);
    }

    void removerObservadorDaTurma() {
        this.turma.deleteObserver(this.aluno);
    }

    /**
     * Retorna o teto de lição visível ao aluno de acordo com o estado atual da matrícula,
     * ou null caso o estado não conceda acesso ao conteúdo.
     */
    public Integer getTetoLicao() {
        if (estado == MatriculaEstadoAtiva.getInstance() || estado == MatriculaEstadoConcluida.getInstance()) {
            return turma.getLicaoAtual();
        }
        if (estado == MatriculaEstadoCongelada.getInstance()) {
            return licaoCongelada;
        }
        return null;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public Integer getLicaoCongelada() {
        return licaoCongelada;
    }

    public int getTentativasItem(String codigoCard) {
        return tentativasPorItem.getOrDefault(codigoCard, 0);
    }

    public Double getMelhorNotaDiaItem(String codigoCard) {
        return melhorNotaDiaPorItem.get(codigoCard);
    }

    public boolean isPrimeiraConclusao(String codigoCard) {
        return !itensConcluidos.contains(codigoCard);
    }

    public boolean isItemTravado(String codigoCard) {
        return itensTravados.contains(codigoCard);
    }

    public int getTotalItensConcluidos() {
        return itensConcluidos.size();
    }

    public void registrarTentativa(ItemLicao item, ResultadoAvaliacao resultado, int xpGanho) {
        if (item == null || resultado == null) {
            throw new IllegalArgumentException("Item e resultado obrigatórios");
        }
        if (xpGanho < 0) {
            throw new IllegalArgumentException("XP ganho inválido");
        }
        String codigo = item.getCodigoCard();
        tentativasPorItem.put(codigo, getTentativasItem(codigo) + 1);
        itensConcluidos.add(codigo);

        if (resultado.getNotaFinal() != null) {
            Double anterior = melhorNotaDiaPorItem.get(codigo);
            if (anterior == null || resultado.getNotaFinal() > anterior) {
                melhorNotaDiaPorItem.put(codigo, resultado.getNotaFinal());
            }
        }
        if (resultado.isTravaAtivada()) {
            itensTravados.add(codigo);
        }
        aluno.adicionarXp(xpGanho);
    }

    @Override
    public String toString() {
        return "MatriculaTurma{" +
                "aluno=" + aluno.getNome() +
                ", turma=" + turma.getNome() +
                ", estado=" + estado.getEstado() +
                '}';
    }
}
