package main.gerenciadores;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.regras.Fome;

/**
 * Gerencia a progressão da fome do jogador a cada tick e verifica
 * se o limite fatal sem alimentação foi atingido.
 */
public class GerenciadorFome {
    private final Fome fome;
    private final Jogador jogador;

    /**
     * Constrói o gerenciador de fome vinculando a regra de fome ao jogador.
     *
     * @param fome instância que armazena o estado atual da fome
     * @param jogador instância do jogador sujeito à morte por fome
     * @throws IllegalArgumentException se {@code fome} ou {@code jogador} forem nulos
     */
    public GerenciadorFome(Fome fome, Jogador jogador) {
        if(fome == null) {
            throw new IllegalArgumentException("A instância de fome não pode ser nula");
        }
        if(jogador == null) {
            throw new IllegalArgumentException("A instância de jogador não pode ser nula");
        }

        this.fome = fome;
        this.jogador = jogador;
    }

    /**
     * Executa o ciclo de atualização da fome na partida.
     */
    public void gerenciar() {
        atualizar();
    }

    /**
     * Soma ao contador de fome o tempo de um tick, em nanossegundos, e marca
     * o jogador como morto ao atingir o limite definido por {@link Fome}.
     */
    protected void atualizar() {
        this.fome.addTempoFomeDecorridoNanos((long) Configuracoes.NANOS_POR_TICK);

        if(this.fome.getTempoFomeDecorridoNanos() >= this.fome.getTempoMorteFomeNanos()) {
            this.jogador.morrer();
        }
    }
}