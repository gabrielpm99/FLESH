import config.Argumentos;
import gui.JanelaJogo;
import javax.swing.SwingUtilities;
import main.Game;

/**
 * Classe principal responsável por iniciar a execução do jogo FLESH.
 */
public class Main {
    /**
     * Construtor privado para impedir a instanciação da classe principal.
     */
    private Main() {}

    /**
     * Ponto de entrada da aplicação. Armazena os argumentos de linha de comando,
     * instancia o núcleo do jogo e inicializa a janela gráfica na thread de eventos do Swing.
     *
     * @param args argumentos passados via linha de comando na inicialização do programa
     */
    public static void main(String[] args) {
        Argumentos.definir(args);

        Game game = new Game();

        SwingUtilities.invokeLater(() -> {
            new JanelaJogo(game);

            game.iniciar();
        });
    }
}