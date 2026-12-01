package englishschool.acesso;

import englishschool.curriculo.ItemLicao;
import englishschool.matricula.MatriculaTurma;

/**
 * Contrato de acesso e prática de itens curriculares (padrão Proxy).
 */
public interface IAcessoLicao {

    String abrirItem(MatriculaTurma matricula, ItemLicao item);

    void validarPermissaoPratica(MatriculaTurma matricula, ItemLicao item);
}
