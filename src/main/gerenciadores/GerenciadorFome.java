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
     * Incrementa o tempo decorrido sem alimentação e marca o jogador como morto
     * caso o tempo limite seja alcançado.
     */
    protected void atualizar() {
        this.fome.addTempoFomeDecorridoNanos((long) Configuracoes.NANOS_POR_TICK);

        long tempo_morte_fome_nanos = this.fome.getTempoMorteFomeMs() * Configuracoes.NANOS_POR_MS;

        if(this.fome.getTempoFomeDecorridoNanos() >= tempo_morte_fome_nanos) {
            this.jogador.morrer();
        }
    }
}