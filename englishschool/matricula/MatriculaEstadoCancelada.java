package englishschool.matricula;

/**
 * Estado final de matrícula cancelada: remove acesso ao conteúdo da turma.
 */
public class MatriculaEstadoCancelada extends MatriculaEstado {

    private static final MatriculaEstadoCancelada instance = new MatriculaEstadoCancelada();

    private MatriculaEstadoCancelada() {}

    public static MatriculaEstadoCancelada getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Cancelada";
    }
}
