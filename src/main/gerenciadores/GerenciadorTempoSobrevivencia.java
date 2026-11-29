package main.gerenciadores;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.regras.TempoSobrevivencia;

/**
 * Gerencia a atualização contínua e o reinício do tempo de sobrevivência
 * do jogador durante a partida.
 */
public class GerenciadorTempoSobrevivencia {
    private final TempoSobrevivencia tempo_sobrevivencia;
    private final Jogador jogador;

    /**
     * Constrói o gerenciador de tempo de sobrevivência associando o contador ao jogador.
     *
     * @param tempo_sobrevivencia instância que armazena o tempo acumulado de sobrevivência
     * @param jogador instância do jogador monitorado
     * @throws IllegalArgumentException se {@code tempo_sobrevivencia} ou {@code jogador} forem nulos
     */
    public GerenciadorTempoSobrevivencia(TempoSobrevivencia tempo_sobrevivencia, Jogador jogador) {
        if(tempo_sobrevivencia == null) {
            throw new IllegalArgumentException("A instância de tempo_sobrevivencia não pode ser nula");
        }
        if(jogador == null) {
            throw new IllegalArgumentException("A instância de jogador não pode ser nula");
        }

        this.tempo_sobrevivencia = tempo_sobrevivencia;
        this.jogador = jogador;
    }

    /**
     * Incrementa o tempo de sobrevivência correspondente a um tick caso o jogador esteja vivo.
     */
    public void gerenciar() {
        if(!(this.jogador.getEstaVivo())) {
            return;
        }

        this.tempo_sobrevivencia.addTempoVivoNanos((long) Configuracoes.NANOS_POR_TICK);
    }

    /**
     * Reinicia o contador de tempo de sobrevivência para zero.
     */
    public void resetar() {
        this.tempo_sobrevivencia.resetar();
    }
}