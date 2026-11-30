package main.regras;

/**
 * Representa a mecânica de fome do jogador, acumulando o tempo decorrido sem consumir
 * monstros até o limite fatal configurado.
 */
public class Fome {
    /** Tempo máximo sem alimentação antes da morte do jogador, em nanossegundos. */
    public static final long TEMPO_MORTE_FOME_NANOS = 5_000_000_000L;

    /** Tempo acumulado sem alimentação, em nanossegundos. */
    private long tempo_fome_decorrido_nanos;

    /**
     * Constrói um controlador de fome com o temporizador zerado.
     */
    public Fome() {
        this.tempo_fome_decorrido_nanos = 0;
    }

    /**
     * Zera o tempo acumulado de fome após o jogador consumir um monstro.
     */
    public void saciarFome() {
        this.tempo_fome_decorrido_nanos = 0;
    }

    /**
     * Reinicia o estado de fome para o valor inicial da partida.
     */
    public void resetar() {
        saciarFome();
    }

    /**
     * Retorna o tempo acumulado sem alimentação em nanossegundos.
     *
     * @return tempo de fome decorrido em nanossegundos
     */
    public long getTempoFomeDecorridoNanos() {
        return this.tempo_fome_decorrido_nanos;
    }

    /**
     * Retorna o limite de tempo sem alimentação antes da morte por fome.
     *
     * @return tempo limite de fome em nanossegundos
     */
    public long getTempoMorteFomeNanos() {
        return TEMPO_MORTE_FOME_NANOS;
    }

    /**
     * Adiciona tempo decorrido ao contador atual de fome do jogador.
     *
     * @param nanos_decorridos tempo em nanossegundos a ser incrementado
     */
    public void addTempoFomeDecorridoNanos(long nanos_decorridos) {
        this.tempo_fome_decorrido_nanos += nanos_decorridos;
    }
}