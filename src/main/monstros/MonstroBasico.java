package main.monstros;

/**
 * Implementação concreta padrão de {@link Monstro} com atributos equilibrados
 * de tamanho, velocidade, distância de fuga e tempo de reaparecimento.
 */
public class MonstroBasico extends Monstro {
    private static final int DIAMETRO_MONSTRO = 24;
    private static final int ALTURA_MONSTRO = DIAMETRO_MONSTRO;
    private static final int LARGURA_MONSTRO = DIAMETRO_MONSTRO;
    private static final int VELOCIDADE_MONSTRO = 1;
    private static final int DISTANCIA_DE_FUGA = 25;
    private static final int CHANCE_TROCA_DIRECAO = 50;

    /** Intervalo de respawn do monstro básico, em nanossegundos. */
    private static final long TEMPO_RESPAWN_MONSTROS_NANOS = 3_000_000_000L;

    /**
     * Constrói um monstro básico com os parâmetros padrão da variante.
     *
     * @param coord_x_inicial coordenada X inicial de referência
     * @param coord_y_inicial coordenada Y inicial de referência
     */
    public MonstroBasico(int coord_x_inicial, int coord_y_inicial) {
        super(LARGURA_MONSTRO, ALTURA_MONSTRO, VELOCIDADE_MONSTRO, DISTANCIA_DE_FUGA, CHANCE_TROCA_DIRECAO);
    }

    /**
     * Retorna o tempo de espera para o reaparecimento do monstro básico.
     *
     * @return tempo de respawn em nanossegundos
     */
    @Override
    public long getTempoRespawnNanos() {
        return TEMPO_RESPAWN_MONSTROS_NANOS;
    }
}