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

public class PainelJogo extends JPanel {
    private static final Font FONTE_DEBUG = new Font("Arial", Font.PLAIN, 32);
    private static final Font FONTE_HUD = new Font("Arial", Font.BOLD, 28);
    
    private final Game game;
    private final boolean debug;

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

    private void desenharTempoSobrevivencia(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String string_tempo_sobrevivencia = String.format("Tempo: %.2fs", this.game.getTempoVivo());
        g2d.drawString(string_tempo_sobrevivencia, 30, 50);

    }

    private void desenharMonstrosConsumidos(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String string_monstros_consumidos = String.format("Monstros consumidos: %d", this.game.getConsumo().getMonstrosConsumidos());
        g2d.drawString(string_monstros_consumidos, 30, 80);
    }

    private void desenharFome(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(FONTE_HUD);

        String fome = String.format("Fome: %d / 5", this.game.getFome().getTempoFomeDecorridoNanos()/Configuracoes.NANOS_POR_SEGUNDO);
        g2d.drawString(fome, 30, 110);
    }
    

    private void desenharHud(Graphics2D g2d) {
        desenharTempoSobrevivencia(g2d);
        desenharMonstrosConsumidos(g2d);
        desenharFome(g2d);
    }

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

    private void desenharDebug(Graphics2D g2d) {
        if (this.debug) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(FONTE_DEBUG);
            g2d.drawString(String.format("SPEED = %.2f", 4.04), 50, 50);
        }
    }
}