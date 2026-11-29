package main.jogadores;

/**
 * Implementação concreta padrão de {@link Jogador} com dimensões e velocidade base.
 */
public class JogadorBasico extends Jogador {
    /** Diâmetro padrão do jogador em pixels. */
    public static final int DIAMETRO_JOGADOR = 16;

    /** Altura padrão do jogador em pixels. */
    public static final int ALTURA_JOGADOR = DIAMETRO_JOGADOR;

    /** Largura padrão do jogador em pixels. */
    public static final int LARGURA_JOGADOR = DIAMETRO_JOGADOR;

    /** Velocidade padrão do jogador em pixels por tick. */
    public static final int VELOCIDADE_JOGADOR = 4;


    /**
     * Constrói um jogador básico utilizando as constantes padrão de tamanho e velocidade.
     */
    public JogadorBasico() {
        super(LARGURA_JOGADOR, ALTURA_JOGADOR, VELOCIDADE_JOGADOR);
    }
}