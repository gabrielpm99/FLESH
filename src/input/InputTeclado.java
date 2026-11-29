package input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import main.jogadores.Jogador;

public class InputTeclado implements KeyListener {
    private final Jogador jogador;
    private final Map<Integer, Consumer<Boolean>> teclasMovimento;
    private final Map<Integer, Runnable> teclasAcao;
    private final Set<Integer> teclasDeAcaoPressionadas;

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

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        this.teclasDeAcaoPressionadas.remove(tecla);
        atualizarMovimento(tecla, false);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    public void limparTeclas() {
        this.teclasDeAcaoPressionadas.clear();
        this.jogador.limparMovimento();
    }

    private void atualizarMovimento(int tecla, boolean acionado) {
        Consumer<Boolean> movimento = this.teclasMovimento.get(tecla);
        if(movimento != null) {
            movimento.accept(acionado);
        }
    }
}
