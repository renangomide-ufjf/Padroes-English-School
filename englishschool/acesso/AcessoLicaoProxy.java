package englishschool.acesso;

import englishschool.curriculo.ItemLicao;
import englishschool.matricula.MatriculaEstadoAtiva;
import englishschool.matricula.MatriculaTurma;

/**
 * Proxy de proteção que aplica as camadas reais de acesso da English's Cool:
 * porta (aluno ativo), escopo (estado da matrícula e teto de lição) e trava de item oral concluído.
 */
public class AcessoLicaoProxy implements IAcessoLicao {

    private AcessoLicaoReal acessoReal;

    private AcessoLicaoReal obterAcessoReal() {
        if (this.acessoReal == null) {
            this.acessoReal = new AcessoLicaoReal();
        }
        return this.acessoReal;
    }

    @Override
    public String abrirItem(MatriculaTurma matricula, ItemLicao item) {
        if (matricula == null || item == null) {
            throw new IllegalArgumentException("Matrícula e item obrigatórios");
        }
        if (!matricula.getAluno().isAtivo()) {
            throw new IllegalArgumentException("Aluno desativado na plataforma");
        }
        Integer teto = matricula.getTetoLicao();
        if (teto == null) {
            throw new IllegalArgumentException("Matrícula sem permissão de acesso ao conteúdo");
        }
        if (item.getNumeroLicao() > teto) {
            throw new IllegalArgumentException("Lição ainda não liberada para o aluno");
        }
        return obterAcessoReal().abrirItem(matricula, item);
    }

    @Override
    public void validarPermissaoPratica(MatriculaTurma matricula, ItemLicao item) {
        abrirItem(matricula, item);
        if (matricula.getEstado() != MatriculaEstadoAtiva.getInstance()) {
            throw new IllegalArgumentException(
                    "Matrícula não permite novas entregas no estado " + matricula.getNomeEstado()
            );
        }
        if (matricula.isItemTravado(item.getCodigoCard())) {
            throw new IllegalStateException("Questão oral já concluída e travada com sucesso");
        }
        obterAcessoReal().validarPermissaoPratica(matricula, item);
    }
}
