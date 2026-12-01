package englishschool.matricula;

import englishschool.curriculo.UnidadeCurricular;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatriculaTurmaTest {

    private Aluno aluno;
    private Turma turma;
    private MatriculaTurma matricula;

    @BeforeEach
    void setUp() {
        aluno = new Aluno("Marina Costa", "marina@englishscool.com");
        UnidadeCurricular livro = new UnidadeCurricular("Livro", "Book 1");
        turma = new Turma("Adults A1 - Ter/Qui", "Prof. Lucas", livro);
        matricula = new MatriculaTurma(aluno, turma);
    }

    @Test
    void deveIniciarPendenteEAtivarComNotificacaoObserver() {
        assertEquals("Pendente", matricula.getNomeEstado());
        assertNull(matricula.getTetoLicao());

        assertFalse(matricula.congelar());
        assertFalse(matricula.reativar());
        assertFalse(matricula.concluir());

        assertTrue(matricula.ativar());
        assertEquals("Ativa", matricula.getNomeEstado());
        assertEquals(0, matricula.getTetoLicao());
        assertEquals("Marina Costa: Matrícula na turma Adults A1 - Ter/Qui alterada para: Ativa",
                aluno.getUltimaNotificacao());
    }

    @Test
    void deveCancelarAPartirDePendente() {
        assertTrue(matricula.cancelar());
        assertEquals("Cancelada", matricula.getNomeEstado());
        assertNull(matricula.getTetoLicao());
    }

    @Test
    void deveValidarTransicoesDeEstadoAtiva() {
        matricula.ativar();
        assertFalse(matricula.ativar());
        assertFalse(matricula.reativar());

        assertTrue(matricula.concluir());
        assertEquals("Concluida", matricula.getNomeEstado());
    }

    @Test
    void deveCongelarTetoDaLicaoEDesinscreverObservadorDaTurma() {
        matricula.ativar();
        turma.avancarLicao(5);
        assertEquals("Marina Costa: Lição 5 liberada na turma Adults A1 - Ter/Qui",
                aluno.getUltimaNotificacao());

        assertTrue(matricula.congelar());
        assertEquals("Congelada", matricula.getNomeEstado());
        assertEquals(5, matricula.getLicaoCongelada());
        assertEquals(5, matricula.getTetoLicao());
        assertEquals("Marina Costa: Matrícula na turma Adults A1 - Ter/Qui alterada para: Congelada",
                aluno.getUltimaNotificacao());

        int totalAntes = aluno.getHistoricoNotificacoes().size();
        turma.avancarLicao(8);
        assertEquals(8, turma.getLicaoAtual());
        assertEquals(5, matricula.getTetoLicao());
        // Aluno congelado não recebe novas notificações da turma
        assertEquals(totalAntes, aluno.getHistoricoNotificacoes().size());
    }

    @Test
    void deveReativarMatriculaCongeladaERetomarNotificacoes() {
        matricula.ativar();
        turma.avancarLicao(4);
        matricula.congelar();

        assertFalse(matricula.ativar());
        assertFalse(matricula.congelar());
        assertFalse(matricula.concluir());

        turma.avancarLicao(7);
        assertTrue(matricula.reativar());
        assertEquals("Ativa", matricula.getNomeEstado());
        assertNull(matricula.getLicaoCongelada());
        assertEquals(7, matricula.getTetoLicao());

        Prova prova = new Prova("Midterm Book 1");
        prova.lancarNota(aluno, 8.5);
        turma.publicarProva(prova);
        assertEquals("Marina Costa: Prova 'Midterm Book 1' publicada na turma Adults A1 - Ter/Qui",
                aluno.getUltimaNotificacao());
    }

    @Test
    void deveCancelarMatriculaAtivaECongelada() {
        matricula.ativar();
        assertTrue(matricula.cancelar());
        assertEquals("Cancelada", matricula.getNomeEstado());

        MatriculaTurma outra = new MatriculaTurma(new Aluno("Pedro", "pedro@es.com"), turma);
        outra.ativar();
        outra.congelar();
        assertTrue(outra.cancelar());
        assertEquals("Cancelada", outra.getNomeEstado());
    }

    @Test
    void naoDeveTransicionarPartindoDeEstadosFinais() {
        matricula.ativar();
        matricula.concluir();
        assertEquals("Concluida", matricula.getNomeEstado());
        assertFalse(matricula.ativar());
        assertFalse(matricula.congelar());
        assertFalse(matricula.reativar());
        assertFalse(matricula.concluir());
        assertFalse(matricula.cancelar());

        MatriculaTurma cancelada = new MatriculaTurma(new Aluno("Ana", "ana@es.com"), turma);
        cancelada.cancelar();
        assertEquals("Cancelada", cancelada.getNomeEstado());
        assertFalse(cancelada.ativar());
        assertFalse(cancelada.congelar());
        assertFalse(cancelada.reativar());
        assertFalse(cancelada.concluir());
        assertFalse(cancelada.cancelar());
    }

    @Test
    void deveCalcularMediaApenasDeProvasPublicadas() {
        matricula.ativar();
        Prova p1 = new Prova("Oral 1");
        p1.lancarNota(aluno, 8.0);
        turma.publicarProva(p1);

        Prova p2Rascunho = new Prova("Final");
        p2Rascunho.lancarNota(aluno, 10.0);
        turma.adicionarProva(p2Rascunho);

        assertEquals(8.0, turma.obterMediaProvasPublicadas(aluno), 0.01);

        turma.publicarProva(p2Rascunho);
        assertEquals(9.0, turma.obterMediaProvasPublicadas(aluno), 0.01);
    }
}
