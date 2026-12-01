package englishschool.matricula;

/**
 * Estado ativo: aluno enxerga até a lição atual da turma, recebe avisos e realiza novas entregas.
 */
public class MatriculaEstadoAtiva extends MatriculaEstado {

    private static final MatriculaEstadoAtiva instance = new MatriculaEstadoAtiva();

    private MatriculaEstadoAtiva() {}

    public static MatriculaEstadoAtiva getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Ativa";
    }

    @Override
    public boolean congelar(MatriculaTurma matricula) {
        matricula.registrarCongelamento(matricula.getTurma().getLicaoAtual());
        matricula.removerObservadorDaTurma();
        matricula.setEstado(MatriculaEstadoCongelada.getInstance());
        return true;
    }

    @Override
    public boolean concluir(MatriculaTurma matricula) {
        matricula.removerObservadorDaTurma();
        matricula.setEstado(MatriculaEstadoConcluida.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(MatriculaTurma matricula) {
        matricula.removerObservadorDaTurma();
        matricula.setEstado(MatriculaEstadoCancelada.getInstance());
        return true;
    }
}
