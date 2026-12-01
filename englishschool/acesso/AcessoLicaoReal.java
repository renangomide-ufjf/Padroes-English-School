package englishschool.acesso;

import englishschool.curriculo.ItemLicao;
import englishschool.matricula.MatriculaTurma;

/**
 * Sujeito real do padrão Proxy que entrega o conteúdo do item após aprovação das camadas de acesso.
 */
public class AcessoLicaoReal implements IAcessoLicao {

    @Override
    public String abrirItem(MatriculaTurma matricula, ItemLicao item) {
        return item.getConteudo();
    }

    @Override
    public void validarPermissaoPratica(MatriculaTurma matricula, ItemLicao item) {
        // Permissão validada pelo Proxy; o sujeito real confirma que a entrega pode prosseguir.
    }
}
