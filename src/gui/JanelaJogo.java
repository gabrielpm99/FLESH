package gui;

import main.Game;
import javax.swing.JFrame;

/**
 * Janela principal da aplicação responsável por hospedar o painel gráfico do jogo
 * e configurar as propriedades básicas da interface Swing.
 */
public class JanelaJogo extends JFrame {
    /**
     * Constrói e exibe a janela principal do jogo, vinculando o {@link PainelJogo}
     * à instância de {@link Game} e solicitando o foco inicial do teclado.
     *
     * @param game instância principal que controla o estado e o loop do jogo
     * @throws IllegalArgumentException se a instância de {@code game} for nula
     */
    public JanelaJogo(Game game) {
        if(game == null) {
            throw new IllegalArgumentException("A instância de game não pode ser nula");
        }


        setTitle("Forever Lasting Edible Slaughter Harvest (FLESH)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PainelJogo painel = new PainelJogo(game);
        add(painel);

        game.setPainel(painel);

        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        painel.requestFocusInWindow();
    }
}