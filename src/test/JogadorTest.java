package test;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.jogadores.JogadorBasico;
import main.mapas.Mapa;
import main.mapas.MapaBasico;

/**
 * Suíte de testes responsável por validar inicialização, movimentação ortogonal,
 * normalização diagonal, bloqueio nas bordas e limpeza de movimento do {@link Jogador}.
 */
public final class JogadorTest {
    /**
     * Construtor privado para impedir a instanciação da classe de testes.
     */
    private JogadorTest() {}

    /**
     * Executa todos os testes de comportamento do jogador.
     */
    public static void executar() {
        Mapa mapa = new MapaBasico();
        mapa.inicializar(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);

        Jogador jogador = new JogadorBasico();
        jogador.inicializar(mapa);

        int x_inicial = jogador.getCoordX();
        int y_inicial = jogador.getCoordY();

        assert jogador.getEstaVivo() : "Jogador deve iniciar vivo";
        assert !jogador.getMovimentouPrimeiraVez() : "Jogador não deve ter se movimentado antes do primeiro comando";

        // Movimento ortogonal para a direita
        jogador.moverParaDireita(true);
        jogador.movimentar(mapa);
        assert jogador.getCoordX() == x_inicial + JogadorBasico.VELOCIDADE_JOGADOR : "Jogador deve avançar conforme sua velocidade";
        assert jogador.getCoordY() == y_inicial : "Eixo Y não deve mudar ao mover apenas para a direita";
        assert jogador.getMovimentouPrimeiraVez() : "Flag de primeiro movimento deve ser ativada";

        // Limpar movimento interrompe deslocamento
        jogador.limparMovimento();
        int x_parado = jogador.getCoordX();
        jogador.movimentar(mapa);
        assert jogador.getCoordX() == x_parado : "Jogador não deve se mover após limparMovimento()";

        // Movimento diagonal aplica normalização por raiz de 2
        int passo_diagonal = (int) Math.round(JogadorBasico.VELOCIDADE_JOGADOR / Math.sqrt(2));
        jogador.moverParaDireita(true);
        jogador.moverParaBaixo(true);
        jogador.movimentar(mapa);
        assert jogador.getCoordX() == x_parado + passo_diagonal : "Deslocamento diagonal em X deve usar passo normalizado";
        assert jogador.getCoordY() == y_inicial + passo_diagonal : "Deslocamento diagonal em Y deve usar passo normalizado";

        // Bloqueio na borda superior esquerda do mapa
        jogador.limparMovimento();
        jogador.inicializar(mapa.getCoordX(), mapa.getCoordY());
        jogador.moverParaCima(true);
        jogador.moverParaEsquerda(true);
        jogador.movimentar(mapa);
        assert jogador.getCoordX() == mapa.getCoordX() : "Jogador não pode ultrapassar a borda esquerda do mapa";
        assert jogador.getCoordY() == mapa.getCoordY() : "Jogador não pode ultrapassar a borda superior do mapa";
    }
}