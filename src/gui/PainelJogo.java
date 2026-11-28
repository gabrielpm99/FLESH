package gui;

import config.Argumentos;
import config.Configuracoes;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.util.Arrays;
import javax.swing.JPanel;
import main.Game;

public class PainelJogo extends JPanel {
    private static final Font FONTE_DEBUG = new Font("Arial", Font.PLAIN, 32);
    
    private final Game game;
    private final boolean debug;

    public PainelJogo(Game game) {
        if(game == null) {
            throw new IllegalArgumentException("A instância de game não pode ser nula");
        }

        this.game = game;
        this.debug = Arrays.asList(Argumentos.obter()).contains("--debug");
        
        addKeyListener(game.getInputTeclado());
        setFocusable(true);

        setPreferredSize(new Dimension(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);
        
        if (this.debug) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(FONTE_DEBUG);
            g2d.drawString(String.format("SPEED = %.2f", 4.04), 50, 50);
        }

        game.desenharElementos(g2d);
        Toolkit.getDefaultToolkit().sync();
    }
}