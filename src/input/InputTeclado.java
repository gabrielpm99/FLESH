package input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import main.jogadores.Jogador;

/**
 * Controlador de entrada via teclado responsável por mapear as teclas de movimentação
 * do jogador e os comandos de ação da partida (pausar e reiniciar).
 */
public class InputTeclado implements KeyListener {
    private final Jogador jogador;
    private final Map<Integer, Consumer<Boolean>> teclasMovimento;
    private final Map<Integer, Runnable> teclasAcao;
    private final Set<Integer> teclasDeAcaoPressionadas;

    /**
     * Constrói o gerenciador de entrada de teclado vinculando as teclas direcionais
     * e WASD ao jogador, além das teclas de atalho para pausa e reinício.
     *
     * @param jogador instância do jogador controlado pelo teclado
     * @param alternarPausa ação executada ao pressionar a tecla de pausa ({@code P})
     * @param resetarJogo ação executada ao pressionar a tecla de reinício ({@code R})
     * @throws IllegalArgumentException se {@code jogador}, {@code alternarPausa} ou {@code resetarJogo} forem nulos
     */
    public InputTeclado(Jogador jogador, Runnable alternarPausa, Runnable resetarJogo) {
        if(jogador == null) {
            throw new IllegalArgumentException("O jogador não pode ser nulo");
        }
        if(alternarPausa == null) {
            throw new IllegalArgumentException("A ação de pausar não pode ser nula");
        }
        if(resetarJogo == null) {
            throw new IllegalArgumentException("A ação de reiniciar não pode ser nula");
        }

        this.jogador = jogador;
        this.teclasMovimento = Map.ofEntries(
            Map.entry(KeyEvent.VK_W, jogador::moverParaCima),
            Map.entry(KeyEvent.VK_UP, jogador::moverParaCima),
            Map.entry(KeyEvent.VK_S, jogador::moverParaBaixo),
            Map.entry(KeyEvent.VK_DOWN, jogador::moverParaBaixo),
            Map.entry(KeyEvent.VK_A, jogador::moverParaEsquerda),
            Map.entry(KeyEvent.VK_LEFT, jogador::moverParaEsquerda),
            Map.entry(KeyEvent.VK_D, jogador::moverParaDireita),
            Map.entry(KeyEvent.VK_RIGHT, jogador::moverParaDireita)
        );
        this.teclasAcao = Map.of(
            KeyEvent.VK_P, alternarPausa,
            KeyEvent.VK_R, resetarJogo
        );
        this.teclasDeAcaoPressionadas = new HashSet<>();
    }

    /**
     * Trata o evento de pressionamento de tecla, acionando comandos pontuais de ação
     * sem repetição contínua ou iniciando o movimento do jogador.
     *
     * @param e evento de teclado disparado pelo Swing
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        Runnable acao = this.teclasAcao.get(tecla);
        if(acao != null) {
            if(this.teclasDeAcaoPressionadas.add(tecla)) {
                acao.run();
            }
            return;
        }

        atualizarMovimento(tecla, true);
    }

    /**
     * Trata o evento de liberação de tecla, liberando o bloqueio de repetição das teclas
     * de ação e interrompendo o movimento correspondente do jogador.
     *
     * @param e evento de teclado disparado pelo Swing
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        this.teclasDeAcaoPressionadas.remove(tecla);
        atualizarMovimento(tecla, false);
    }

    /**
     * Método exigido pela interface {@link KeyListener}, sem utilização nesta implementação.
     *
     * @param e evento de caractere digitado
     */
    @Override
    public void keyTyped(KeyEvent e) {}

    /**
     * Limpa o registro de teclas de ação pressionadas e interrompe todas as direções
     * de movimento do jogador, útil quando a janela perde o foco.
     */
    public void limparTeclas() {
        this.teclasDeAcaoPressionadas.clear();
        this.jogador.limparMovimento();
    }

    /**
     * Atualiza o estado de movimentação do jogador correspondente à tecla informada.
     *
     * @param tecla código da tecla pressionada ou liberada
     * @param acionado {@code true} para iniciar o movimento na direção; {@code false} para parar
     */
    private void atualizarMovimento(int tecla, boolean acionado) {
        Consumer<Boolean> movimento = this.teclasMovimento.get(tecla);
        if(movimento != null) {
            movimento.accept(acionado);
        }
    }
}