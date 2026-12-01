package englishschool.matricula;

/**
 * Estado inicial da matrícula antes da ativação em turma.
 */
public class MatriculaEstadoPendente extends MatriculaEstado {

    private static final MatriculaEstadoPendente instance = new MatriculaEstadoPendente();

    private MatriculaEstadoPendente() {}

    public static MatriculaEstadoPendente getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Pendente";
    }

    @Override
    public boolean ativar(MatriculaTurma matricula) {
        matricula.limparCongelamento();
        matricula.inscreverObservadorNaTurma();
        matricula.setEstado(MatriculaEstadoAtiva.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(MatriculaTurma matricula) {
        matricula.setEstado(MatriculaEstadoCancelada.getInstance());
        return true;
    }
}
