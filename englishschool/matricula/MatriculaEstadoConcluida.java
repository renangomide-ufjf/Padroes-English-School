package englishschool.matricula;

/**
 * Estado final de matrícula concluída com sucesso.
 */
public class MatriculaEstadoConcluida extends MatriculaEstado {

    private static final MatriculaEstadoConcluida instance = new MatriculaEstadoConcluida();

    private MatriculaEstadoConcluida() {}

    public static MatriculaEstadoConcluida getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Concluida";
    }
}
