package gui;

import config.Argumentos;
import config.Configuracoes;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;
import javax.swing.JPanel;
import main.Game;

/**
 * Painel gráfico principal responsável por renderizar os elementos do jogo,
 * o HUD informativo, mensagens de estado e informações de depuração.
 */
public class PainelJogo extends JPanel {
    private static final Font FONTE_DEBUG = new Font("Arial", Font.PLAIN, 32);
    private static final Font FONTE_HUD = new Font("Arial", Font.BOLD, 28);
    
    private final Game game;
    private final boolean debug;

    /**
     * Constrói o painel de renderização do jogo, configurando suas dimensões,
     * o ouvinte de teclado e o tratamento de perda de foco.
     *
     * @param game instância principal que gerencia o estado e os elementos da partida
     * @throws IllegalArgumentException se a instância de {@code game} for nula
     */
    public PainelJogo(Game game) {
        if(game == null) {
            throw new IllegalArgumentException("A instância de game não pode ser nula");
        }

        this.game = game;
        this.debug = Arrays.asList(Argumentos.obter()).contains("--debug");
        
        addKeyListener(game.getInputTeclado());
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                game.getInputTeclado().limparTeclas();
            }
        });
        setFocusable(true);

        setPreferredSize(new Dimension(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA));
    }

    /**
     * Desenha o fundo, os elementos da partida, o HUD e os avisos de estado
     * no componente gráfico.
     *
     * @param g contexto gráfico fornecido pelo Swing para pintura do painel
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);

        game.desenharElementos(g2d);

        desenharDebug(g2d);
        desenharHud(g2d);
        desenharEstadoJogo(g2d);

        Toolkit.getDefaultToolkit().sync();
    }

    /**
     * Renderiza o cronômetro com o tempo total de sobrevivência do jogador.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar o texto
     */
    private void desenharTempoSobrevivencia(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String string_tempo_sobrevivencia = String.format("Tempo: %.2fs", this.game.getTempoVivo());
        g2d.drawString(string_tempo_sobrevivencia, 30, 50);

    }

    /**
     * Renderiza o contador de monstros consumidos pelo jogador na partida atual.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar o texto
     */
    private void desenharMonstrosConsumidos(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String string_monstros_consumidos = String.format("Monstros consumidos: %d", this.game.getConsumo().getMonstrosConsumidos());
        g2d.drawString(string_monstros_consumidos, 30, 80);
    }

    /**
     * Renderiza o tempo decorrido desde a última alimentação, em segundos com
     * duas casas decimais.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar o texto
     */
    private void desenharFome(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String fome = String.format("Fome: %.2f / 5,00", (double) this.game.getFome().getTempoFomeDecorridoNanos() / Configuracoes.NANOS_POR_SEGUNDO);
        g2d.drawString(fome, 30, 110);
    }
    

    /**
     * Agrupa e desenha todos os indicadores visuais da interface do jogador (HUD).
     *
     * @param g2d contexto gráfico 2D utilizado para renderizar o HUD
     */
    private void desenharHud(Graphics2D g2d) {
        desenharTempoSobrevivencia(g2d);
        desenharMonstrosConsumidos(g2d);
        desenharFome(g2d);
    }

    /**
     * Exibe mensagens centralizadas na tela quando a partida está pausada ou encerrada.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar o aviso de estado
     */
    private void desenharEstadoJogo(Graphics2D g2d) {
        String estado = null;
        if(!this.game.getJogador().getEstaVivo()) {
            estado = "FIM DE JOGO - R para reiniciar";
        } else if(this.game.getPausado()) {
            estado = "PAUSADO - P para continuar";
        }

        if(estado != null) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(FONTE_HUD);
            int x = (getWidth() - g2d.getFontMetrics().stringWidth(estado)) / 2;
            int y = getHeight() / 2;
            g2d.drawString(estado, x, y);
        }
    }

    /**
     * Renderiza informações auxiliares de depuração caso a flag {@code --debug} esteja ativa.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar as informações de debug
     */
    private void desenharDebug(Graphics2D g2d) {
        if (this.debug) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(FONTE_DEBUG);
            g2d.drawString(String.format("SPEED = %.2f", 4.04), 50, 50);
        }
    }
}