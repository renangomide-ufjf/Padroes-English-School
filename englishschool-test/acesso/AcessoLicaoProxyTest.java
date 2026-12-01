package englishschool.acesso;

import englishschool.avaliacao.ResultadoAvaliacao;
import englishschool.curriculo.ItemLicao;
import englishschool.curriculo.TipoItemLicao;
import englishschool.curriculo.UnidadeCurricular;
import englishschool.matricula.Aluno;
import englishschool.matricula.MatriculaTurma;
import englishschool.matricula.Turma;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AcessoLicaoProxyTest {

    private Aluno aluno;
    private Turma turma;
    private MatriculaTurma matricula;
    private AcessoLicaoProxy proxy;
    private ItemLicao itemLicao1;
    private ItemLicao itemLicao5;
    private ItemLicao itemOralLicao3;

    @BeforeEach
    void setUp() {
        aluno = new Aluno("Carlos Mendes", "carlos@englishscool.com");
        UnidadeCurricular livro = new UnidadeCurricular("Livro", "Book 1");
        turma = new Turma("Teens A1", "Prof. Julia", livro);
        matricula = new MatriculaTurma(aluno, turma);
        proxy = new AcessoLicaoProxy();

        itemLicao1 = new ItemLicao("1.1.01", "Greetings", 1, TipoItemLicao.FLASHCARD, "Hello");
        itemOralLicao3 = new ItemLicao("3.2.01", "Daily routine", 3, TipoItemLicao.QUESTAO_FALADA, "I study English");
        itemLicao5 = new ItemLicao("5.1.01", "Past simple", 5, TipoItemLicao.QUESTAO_ESCRITA, "I worked yesterday");
    }

    @Test
    void deveBloquearAlunoDesativadoNaPorta() {
        matricula.ativar();
        turma.avancarLicao(5);
        aluno.desativar();

        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> proxy.abrirItem(matricula, itemLicao1)
        );
        assertEquals("Aluno desativado na plataforma", erro.getMessage());
    }

    @Test
    void deveBloquearMatriculaPendenteOuCancelada() {
        IllegalArgumentException erroPendente = assertThrows(
                IllegalArgumentException.class,
                () -> proxy.abrirItem(matricula, itemLicao1)
        );
        assertEquals("Matrícula sem permissão de acesso ao conteúdo", erroPendente.getMessage());

        matricula.cancelar();
        IllegalArgumentException erroCancelada = assertThrows(
                IllegalArgumentException.class,
                () -> proxy.abrirItem(matricula, itemLicao1)
        );
        assertEquals("Matrícula sem permissão de acesso ao conteúdo", erroCancelada.getMessage());
    }

    @Test
    void devePermitirApenasAteATetoDaTurmaQuandoAtiva() {
        matricula.ativar();
        turma.avancarLicao(3);

        assertTrue(proxy.abrirItem(matricula, itemLicao1).contains("1.1.01"));
        assertDoesNotThrow(() -> proxy.validarPermissaoPratica(matricula, itemLicao1));

        IllegalArgumentException erroLicaoFutura = assertThrows(
                IllegalArgumentException.class,
                () -> proxy.abrirItem(matricula, itemLicao5)
        );
        assertEquals("Lição ainda não liberada para o aluno", erroLicaoFutura.getMessage());
    }

    @Test
    void devePermitirLeituraAteLicaoCongeladaSemPermitirNovaPratica() {
        matricula.ativar();
        turma.avancarLicao(3);
        matricula.congelar();
        turma.avancarLicao(6);

        // Leitura permitida até a lição congelada (3), bloqueada acima (5)
        assertTrue(proxy.abrirItem(matricula, itemOralLicao3).contains("3.2.01"));
        assertThrows(IllegalArgumentException.class, () -> proxy.abrirItem(matricula, itemLicao5));

        // Escrita/prática bloqueada em estado Congelada
        IllegalArgumentException erroPratica = assertThrows(
                IllegalArgumentException.class,
                () -> proxy.validarPermissaoPratica(matricula, itemOralLicao3)
        );
        assertEquals("Matrícula não permite novas entregas no estado Congelada", erroPratica.getMessage());
    }

    @Test
    void deveBloquearNovaTentativaQuandoItemOralJaTravado() {
        matricula.ativar();
        turma.avancarLicao(3);
        matricula.registrarTentativa(
                itemOralLicao3,
                new ResultadoAvaliacao(95.0, false, true, "Excelente pronúncia!"),
                14
        );

        IllegalStateException erroTrava = assertThrows(
                IllegalStateException.class,
                () -> proxy.validarPermissaoPratica(matricula, itemOralLicao3)
        );
        assertEquals("Questão oral já concluída e travada com sucesso", erroTrava.getMessage());
    }
}
