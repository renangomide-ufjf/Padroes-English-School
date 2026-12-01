package englishschool.fachada;

import englishschool.acesso.AcessoLicaoProxy;
import englishschool.acesso.IAcessoLicao;
import englishschool.avaliacao.AvaliadorItemFactory;
import englishschool.avaliacao.IAvaliadorItem;
import englishschool.avaliacao.ResultadoAvaliacao;
import englishschool.config.ParametrosEscola;
import englishschool.curriculo.ItemLicao;
import englishschool.matricula.MatriculaEstadoAtiva;
import englishschool.matricula.MatriculaTurma;
import englishschool.xp.CalculadoraXp;
import englishschool.xp.RegraXp;
import englishschool.xp.RegraXpV2;

/**
 * Fachada principal da English's Cool (padrão Facade):
 * orquestra controle de acesso (Proxy), avaliação (Factory Method), XP (Strategy),
 * progresso/estado (State) e requisitos acadêmico-financeiros de conclusão (Singleton).
 */
public class PlataformaEscolaFacade {

    private final IAcessoLicao acessoLicao;
    private RegraXp regraXp;

    public PlataformaEscolaFacade() {
        this(new RegraXpV2());
    }

    public PlataformaEscolaFacade(RegraXp regraXp) {
        if (regraXp == null) {
            throw new IllegalArgumentException("Regra de XP obrigatória");
        }
        this.acessoLicao = new AcessoLicaoProxy();
        this.regraXp = regraXp;
    }

    public RegraXp getRegraXp() {
        return regraXp;
    }

    public void setRegraXp(RegraXp regraXp) {
        if (regraXp == null) {
            throw new IllegalArgumentException("Regra de XP obrigatória");
        }
        this.regraXp = regraXp;
    }

    public String consultarItem(MatriculaTurma matricula, ItemLicao item) {
        return acessoLicao.abrirItem(matricula, item);
    }

    public ResultadoPratica realizarPratica(MatriculaTurma matricula, ItemLicao item, String resposta) {
        acessoLicao.validarPermissaoPratica(matricula, item);

        IAvaliadorItem avaliador = AvaliadorItemFactory.obterAvaliador(item.getTipo());
        int tentativasAnteriores = matricula.getTentativasItem(item.getCodigoCard());
        ResultadoAvaliacao avaliacao = avaliador.avaliar(item, resposta, tentativasAnteriores);

        Double melhorNotaAnterior = matricula.getMelhorNotaDiaItem(item.getCodigoCard());
        boolean primeiraConclusao = matricula.isPrimeiraConclusao(item.getCodigoCard());
        int xpGanho = new CalculadoraXp(avaliacao.getNotaFinal(), melhorNotaAnterior, primeiraConclusao)
                .calcular(regraXp);

        matricula.registrarTentativa(item, avaliacao, xpGanho);
        return new ResultadoPratica(item, avaliacao, xpGanho, matricula.getAluno().getXpTotal());
    }

    public boolean verificarAptoParaConclusao(MatriculaTurma matricula) {
        if (matricula == null) {
            throw new IllegalArgumentException("Matrícula obrigatória");
        }
        if (matricula.getEstado() != MatriculaEstadoAtiva.getInstance()) {
            return false;
        }
        if (matricula.getAluno().isPendenciaFinanceira()) {
            return false;
        }
        ParametrosEscola parametros = ParametrosEscola.getInstance();
        if (matricula.getTurma().getLicaoAtual() < parametros.getLicoesMinimasParaConclusao()) {
            return false;
        }
        Double mediaProvas = matricula.getTurma().obterMediaProvasPublicadas(matricula.getAluno());
        return mediaProvas != null && mediaProvas >= parametros.getNotaMinimaAprovacaoProva();
    }

    public boolean concluirCursoSeApto(MatriculaTurma matricula) {
        if (!verificarAptoParaConclusao(matricula)) {
            return false;
        }
        return matricula.concluir();
    }
}
