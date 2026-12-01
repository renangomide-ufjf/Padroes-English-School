package englishschool.matricula;

/**
 * Estado abstrato do ciclo de vida da matrícula na turma (padrão State).
 */
public abstract class MatriculaEstado {

    public abstract String getEstado();

    public boolean ativar(MatriculaTurma matricula) {
        return false;
    }

    public boolean congelar(MatriculaTurma matricula) {
        return false;
    }

    public boolean reativar(MatriculaTurma matricula) {
        return false;
    }

    public boolean concluir(MatriculaTurma matricula) {
        return false;
    }

    public boolean cancelar(MatriculaTurma matricula) {
        return false;
    }
}
