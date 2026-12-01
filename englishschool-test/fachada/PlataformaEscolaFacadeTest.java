package englishschool.fachada;

import englishschool.config.ParametrosEscola;
import englishschool.curriculo.ItemLicao;
import englishschool.curriculo.TipoItemLicao;
import englishschool.curriculo.UnidadeCurricular;
import englishschool.matricula.Aluno;
import englishschool.matricula.MatriculaTurma;
import englishschool.matricula.Prova;
import englishschool.matricula.Turma;
import englishschool.xp.RegraXpV1;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlataformaEscolaFacadeTest {

    private UnidadeCurricular livro;
    private ItemLicao flashcard;
    private ItemLicao questaoEscrita;
    private ItemLicao questaoFalada;
    private Turma turma;
    private Aluno aluno;
    private MatriculaTurma matricula;
    private PlataformaEscolaFacade facade;

    @BeforeEach
    void setUp() {
        ParametrosEscola.getInstance().restaurarPadroes();

        livro = new UnidadeCurricular("Livro", "Book 1");
        UnidadeCurricular licao1 = new UnidadeCurricular("Lição", "Lesson 1", 1);
        UnidadeCurricular licao2 = new UnidadeCurricular("Lição", "Lesson 2", 2);

        flashcard = new ItemLicao("1.1.01", "Airport", 1, TipoItemLicao.FLASHCARD, "Airport");
        questaoEscrita = new ItemLicao("2.1.01", "Write about your job", 2, TipoItemLicao.QUESTAO_ESCRITA, "I am a software engineer");
        questaoFalada = new ItemLicao("2.2.01", "Speak about your routine", 2, TipoItemLicao.QUESTAO_FALADA, "I study English every morning");

        licao1.addConteudo(flashcard);
        licao2.addConteudo(questaoEscrita);
        licao2.addConteudo(questaoFalada);
        livro.addConteudo(licao1);
        livro.addConteudo(licao2);

        turma = new Turma("Adults A1 - Noturno", "Prof. Rafael", livro);
        aluno = new Aluno("Beatriz Lima", "beatriz@englishscool.com");
        matricula = new MatriculaTurma(aluno, turma);
        facade = new PlataformaEscolaFacade();
    }

    @AfterEach
    void restaurarPadroes() {
        ParametrosEscola.getInstance().restaurarPadroes();
    }

    @Test
    void deveExecutarFluxoIntegradoDosOitoPadroesComSucesso() {
        // Composite: 3 itens no livro
        assertEquals(3, livro.contarItens());

        // State + Observer: ativa matrícula e avança turma até a lição 2
        assertTrue(matricula.ativar());
        turma.avancarLicao(2);
        assertEquals("Beatriz Lima: Lição 2 liberada na turma Adults A1 - Noturno", aluno.getUltimaNotificacao());

        // Proxy + Facade: consulta item liberado
        assertTrue(facade.consultarItem(matricula, flashcard).contains("Airport"));

        // Factory Method (Flashcard) + Strategy (XP v2): nota null recebe apenas 2 XP base
        ResultadoPratica r1 = facade.realizarPratica(matricula, flashcard, null);
        assertNull(r1.getAvaliacao().getNotaFinal());
        assertEquals(2, r1.getXpGanho());
        assertEquals(2, aluno.getXpTotal());

        // Factory Method (QuestaoEscrita) + Strategy (XP v2): primeira tentativa 60% -> base(2) + faixa5(5) = 7
        ResultadoPratica r2 = facade.realizarPratica(matricula, questaoEscrita, "I am software");
        assertEquals(60.0, r2.getAvaliacao().getNotaFinal(), 0.01);
        assertEquals(7, r2.getXpGanho());
        assertEquals(9, aluno.getXpTotal());

        // Melhoria no mesmo dia para 100% -> base(0) + delta(12 - 5) = 7
        ResultadoPratica r3 = facade.realizarPratica(matricula, questaoEscrita, "I am a software engineer");
        assertEquals(100.0, r3.getAvaliacao().getNotaFinal(), 0.01);
        assertEquals(7, r3.getXpGanho());
        assertEquals(16, aluno.getXpTotal());

        // Factory Method (QuestaoFalada): nota >= 70 ativa trava no Proxy
        ResultadoPratica r4 = facade.realizarPratica(matricula, questaoFalada, "I study English every morning");
        assertTrue(r4.getAvaliacao().isTravaAtivada());
        assertThrows(IllegalStateException.class, () -> facade.realizarPratica(matricula, questaoFalada, "I study English"));
    }

    @Test
    void devePermitirTrocaDinamicaDeEstrategiaDeXp() {
        matricula.ativar();
        turma.avancarLicao(2);

        facade.setRegraXp(new RegraXpV1());
        ResultadoPratica rFlashcard = facade.realizarPratica(matricula, flashcard, null);
        assertEquals(0, rFlashcard.getXpGanho());

        ResultadoPratica rEscrita = facade.realizarPratica(matricula, questaoEscrita, "I am a software engineer");
        assertEquals(12, rEscrita.getXpGanho());
        assertEquals(12, aluno.getXpTotal());
    }

    @Test
    void deveVerificarRequisitosDeConclusaoAntesDeConcluirCurso() {
        matricula.ativar();
        turma.avancarLicao(10);

        Prova provaFinal = new Prova("Final Book 1");
        provaFinal.lancarNota(aluno, 8.5);
        turma.publicarProva(provaFinal);

        // Faltam lições mínimas (20)
        assertFalse(facade.verificarAptoParaConclusao(matricula));
        assertFalse(facade.concluirCursoSeApto(matricula));
        assertEquals("Ativa", matricula.getNomeEstado());

        // Avança até a lição 20, mas coloca pendência financeira
        turma.avancarLicao(20);
        aluno.setPendenciaFinanceira(true);
        assertFalse(facade.verificarAptoParaConclusao(matricula));

        // Quita pendência: agora conclui via Facade + State + Observer
        aluno.setPendenciaFinanceira(false);
        assertTrue(facade.verificarAptoParaConclusao(matricula));
        assertTrue(facade.concluirCursoSeApto(matricula));
        assertEquals("Concluida", matricula.getNomeEstado());
        assertEquals("Beatriz Lima: Matrícula na turma Adults A1 - Noturno alterada para: Concluida",
                aluno.getUltimaNotificacao());
    }
}
