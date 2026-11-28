package main.monstros;

public class MonstroBasico extends Monstro {
    private static final int DIAMETRO_MONSTRO = 24;
    private static final int ALTURA_MONSTRO = DIAMETRO_MONSTRO;
    private static final int LARGURA_MONSTRO = DIAMETRO_MONSTRO;
    private static final int VELOCIDADE_MONSTRO = 1;
    private static final int DISTANCIA_DE_FUGA = 75;
    private static final int CHANCE_TROCA_DIRECAO = 50;

    private static final int TEMPO_RESPAWN_MONSTROS_MS = 3000;

    public MonstroBasico(int coord_x_inicial, int coord_y_inicial) {
        super(LARGURA_MONSTRO, ALTURA_MONSTRO, VELOCIDADE_MONSTRO, DISTANCIA_DE_FUGA, CHANCE_TROCA_DIRECAO);
    }

    @Override
    public int getTempoRespawnMs() {
        return TEMPO_RESPAWN_MONSTROS_MS;
    }
}
