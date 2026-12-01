package englishschool.matricula;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

/**
 * Aluno da English's Cool que recebe notificações de turmas e matrículas (padrão Observer).
 */
@SuppressWarnings("deprecation")
public class Aluno implements Observer {

    private String nome;
    private String email;
    private boolean ativo;
    private boolean pendenciaFinanceira;
    private int xpTotal;
    private String ultimaNotificacao;
    private final List<String> historicoNotificacoes;

    public Aluno(String nome, String email) {
        setNome(nome);
        setEmail(email);
        this.ativo = true;
        this.pendenciaFinanceira = false;
        this.xpTotal = 0;
        this.historicoNotificacoes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public final void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do aluno obrigatório");
        }
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public final void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail do aluno obrigatório");
        }
        this.email = email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void desativar() {
        this.ativo = false;
    }

    public void reativar() {
        this.ativo = true;
    }

    public boolean isPendenciaFinanceira() {
        return pendenciaFinanceira;
    }

    public void setPendenciaFinanceira(boolean pendenciaFinanceira) {
        this.pendenciaFinanceira = pendenciaFinanceira;
    }

    public int getXpTotal() {
        return xpTotal;
    }

    public void adicionarXp(int xp) {
        if (xp < 0) {
            throw new IllegalArgumentException("XP negativo inválido");
        }
        this.xpTotal += xp;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public List<String> getHistoricoNotificacoes() {
        return Collections.unmodifiableList(historicoNotificacoes);
    }

    @Override
    public void update(Observable origem, Object argumento) {
        String corpo = (argumento != null) ? argumento.toString() : origem.toString();
        String mensagem = this.nome + ": " + corpo;
        this.ultimaNotificacao = mensagem;
        this.historicoNotificacoes.add(mensagem);
    }
}
