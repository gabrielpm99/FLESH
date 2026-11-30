package test;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.jogadores.JogadorBasico;
import main.mapas.Mapa;
import main.mapas.MapaBasico;
import main.monstros.Monstro;
import main.monstros.MonstroBasico;

/**
 * Suíte de testes responsável por validar a detecção de colisão circular entre entidades
 * e a detecção de colisão retangular com os limites do mapa.
 */
public final class ColisoesTest {
    /**
     * Construtor privado para impedir a instanciação da classe de testes.
     */
    private ColisoesTest() {}

    /**
     * Executa os cenários de teste de colisão circular e retangular.
     */
    public static void executar() {
        testarColisaoCircular();
        testarColisaoRetangularMapa();
    }

    /**
     * Verifica colisão entre duas entidades próximas e ausência de colisão quando afastadas.
     */
    private static void testarColisaoCircular() {
        Jogador jogador = new JogadorBasico();
        Monstro monstro = new MonstroBasico(0, 0);

        jogador.inicializar(100, 100);
        monstro.inicializar(105, 105);
        assert jogador.checarColisaoCirculos(jogador, monstro) : "Entidades próximas devem acusar colisão circular";

        monstro.inicializar(300, 300);
        assert !jogador.checarColisaoCirculos(jogador, monstro) : "Entidades distantes não devem acusar colisão circular";
    }

    /**
     * Verifica se entidades dentro da arena não colidem com as bordas e se entidades
     * além dos limites do mapa são detectadas.
     */
    private static void testarColisaoRetangularMapa() {
        Mapa mapa = new MapaBasico();
        mapa.inicializar(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);

        Jogador jogador = new JogadorBasico();
        jogador.inicializar(mapa);
        assert !mapa.checarColisaoRetangulo(jogador) : "Jogador no centro do mapa não deve colidir com as bordas";

        jogador.inicializar(mapa.getCoordX() - 1, mapa.getCoordY());
        assert mapa.checarColisaoRetangulo(jogador) : "Jogador além da borda esquerda deve acusar colisão retangular";

        jogador.inicializar(mapa.getCoordX(), (mapa.getCoordY() + mapa.getAltura()) - jogador.getAltura() + 1);
        assert mapa.checarColisaoRetangulo(jogador) : "Jogador além da borda inferior deve acusar colisão retangular";
    }
}