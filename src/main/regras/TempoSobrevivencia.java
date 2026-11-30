package main.regras;

import config.Configuracoes;

/**
 * Armazena e converte o tempo total em que o jogador permaneceu vivo durante a partida.
 */
public class TempoSobrevivencia {
    /** Tempo acumulado de sobrevivência do jogador, em nanossegundos. */
    private long tempo_vivo_nanos;

    /**
     * Constrói um contador de tempo de sobrevivência inicializado em zero.
     */
    public TempoSobrevivencia() {
        this.tempo_vivo_nanos = 0;
    }

    /**
     * Incrementa o tempo acumulado de sobrevivência do jogador.
     *
     * @param nanos tempo em nanossegundos a ser somado
     * @throws IllegalArgumentException se {@code nanos} for negativo
     */
    public void addTempoVivoNanos(long nanos) {
        if(nanos < 0) {
            throw new IllegalArgumentException("O tempo em nanos não pode ser negativo");
        }

        this.tempo_vivo_nanos += nanos;
    }

    /**
     * Zera o tempo acumulado de sobrevivência.
     */
    public void resetar() {
        this.tempo_vivo_nanos = 0;
    }

    /**
     * Retorna o tempo total de sobrevivência convertido para segundos.
     *
     * @return tempo vivo em segundos com precisão decimal
     */
    public double getTempoVivoSegundos() {
        return (double) this.tempo_vivo_nanos / Configuracoes.NANOS_POR_SEGUNDO;
    }
}