package test;

import config.Configuracoes;
import gui.JanelaJogo;
import gui.PainelJogo;
import input.InputTeclado;
import java.util.ArrayList;
import main.Game;
import main.GameLoop;
import main.geradores.GeradorMonstros;
import main.gerenciadores.GerenciadorFome;
import main.gerenciadores.GerenciadorMonstros;
import main.gerenciadores.GerenciadorSerras;
import main.gerenciadores.GerenciadorTempoSobrevivencia;
import main.jogadores.Jogador;
import main.jogadores.JogadorBasico;
import main.mapas.Mapa;
import main.mapas.MapaBasico;
import main.monstros.Monstro;
import main.monstros.MonstroBasico;
import main.regras.Consumo;
import main.regras.Fome;
import main.regras.TempoSobrevivencia;
import main.serras.Serra;
import main.serras.SerraPrimeira;

/**
 * Classe responsável por testar se construtores e métodos do projeto
 * rejeitam argumentos nulos lançando {@link IllegalArgumentException}.
 */
public final class ParametrosNulosTest {
    /**
     * Construtor privado para impedir a instanciação da classe de testes.
     */
    private ParametrosNulosTest() {}

    /**
     * Executa as verificações de validação defensiva para parâmetros nulos.
     */
    public static void executar() {
        Mapa mapa = new MapaBasico();
        mapa.inicializar(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);
        Jogador jogador = new JogadorBasico();
        Monstro monstro = new MonstroBasico(0, 0);
        Serra serra = new SerraPrimeira();
        Consumo consumo = new Consumo();
        Fome fome = new Fome();
        TempoSobrevivencia tempo = new TempoSobrevivencia();
        Game game = new Game();

        // Construtores com parâmetros nulos
        esperarExcecao(() -> new PainelJogo(null), "PainelJogo deve rejeitar Game nulo");
        esperarExcecao(() -> new JanelaJogo(null), "JanelaJogo deve rejeitar Game nulo");
        esperarExcecao(() -> new InputTeclado(null, () -> {}, () -> {}), "InputTeclado deve rejeitar Jogador nulo");
        esperarExcecao(() -> new InputTeclado(jogador, null, () -> {}), "InputTeclado deve rejeitar ação de pausa nula");
        esperarExcecao(() -> new InputTeclado(jogador, () -> {}, null), "InputTeclado deve rejeitar ação de reset nula");
        esperarExcecao(() -> new GameLoop(null, () -> {}), "GameLoop deve rejeitar callback de atualização nulo");
        esperarExcecao(() -> new GameLoop(() -> {}, null), "GameLoop deve rejeitar callback de painel nulo");
        esperarExcecao(() -> new GerenciadorFome(null, jogador), "GerenciadorFome deve rejeitar Fome nula");
        esperarExcecao(() -> new GerenciadorFome(fome, null), "GerenciadorFome deve rejeitar Jogador nulo");
        esperarExcecao(() -> new GerenciadorTempoSobrevivencia(null, jogador), "GerenciadorTempoSobrevivencia deve rejeitar TempoSobrevivencia nulo");
        esperarExcecao(() -> new GerenciadorTempoSobrevivencia(tempo, null), "GerenciadorTempoSobrevivencia deve rejeitar Jogador nulo");
        esperarExcecao(() -> new GerenciadorSerras(null, jogador, mapa, consumo::getEstagio), "GerenciadorSerras deve rejeitar Gerador nulo");
        esperarExcecao(() -> new GerenciadorMonstros(new GeradorMonstros(mapa, jogador), jogador, mapa, null, fome, new ArrayList<>()), "GerenciadorMonstros deve rejeitar Consumo nulo");
        esperarExcecao(() -> new GerenciadorMonstros(new GeradorMonstros(mapa, jogador), jogador, mapa, consumo, null, new ArrayList<>()), "GerenciadorMonstros deve rejeitar Fome nula");
        esperarExcecao(() -> new GerenciadorMonstros(new GeradorMonstros(mapa, jogador), jogador, mapa, consumo, fome, null), "GerenciadorMonstros deve rejeitar lista de serras nula");

        // Métodos de domínio com parâmetros nulos
        esperarExcecao(() -> jogador.movimentar(null), "Jogador.movimentar deve rejeitar Mapa nulo");
        esperarExcecao(() -> monstro.movimentar(null), "Monstro.movimentar deve rejeitar Mapa nulo");
        esperarExcecao(() -> monstro.calcularDirecaoFuga(null), "Monstro.calcularDirecaoFuga deve rejeitar Entidade nula");
        esperarExcecao(() -> serra.movimentar(null), "Serra.movimentar deve rejeitar Mapa nulo");
        esperarExcecao(() -> mapa.checarColisaoRetangulo(null), "Mapa.checarColisaoRetangulo deve rejeitar Entidade nula");
        esperarExcecao(() -> game.setPainel(null), "Game.setPainel deve rejeitar PainelJogo nulo");
        esperarExcecao(() -> game.desenharElementos(null), "Game.desenharElementos deve rejeitar Graphics2D nulo");
    }

    /**
     * Executa uma ação e falha o teste caso {@link IllegalArgumentException} não seja lançada.
     *
     * @param acao rotina esperada para lançar exceção
     * @param mensagem descrição exibida se a exceção não ocorrer
     */
    private static void esperarExcecao(Runnable acao, String mensagem) {
        try {
            acao.run();
            assert false : mensagem;
        } catch (IllegalArgumentException e) {
            // Exceção esperada
        }
    }
}