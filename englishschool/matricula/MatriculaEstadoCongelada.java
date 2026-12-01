package englishschool.matricula;

/**
 * Estado congelado: espelha saída temporal com teto congelado (frozen_lesson_number),
 * mantendo leitura do conteúdo anterior sem receber novos avisos ou enviar práticas.
 */
public class MatriculaEstadoCongelada extends MatriculaEstado {

    private static final MatriculaEstadoCongelada instance = new MatriculaEstadoCongelada();

    private MatriculaEstadoCongelada() {}

    public static MatriculaEstadoCongelada getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Congelada";
    }

    @Override
    public boolean reativar(MatriculaTurma matricula) {
        matricula.limparCongelamento();
        matricula.inscreverObservadorNaTurma();
        matricula.setEstado(MatriculaEstadoAtiva.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(MatriculaTurma matricula) {
        matricula.removerObservadorDaTurma();
        matricula.setEstado(MatriculaEstadoCancelada.getInstance());
        return true;
    }
}
