package main.jogadores;

public class JogadorBasico extends Jogador {
    public static final int DIAMETRO_JOGADOR = 16;
    public static final int ALTURA_JOGADOR = DIAMETRO_JOGADOR;
    public static final int LARGURA_JOGADOR = DIAMETRO_JOGADOR;
    public static final int VELOCIDADE_JOGADOR = 4;


    public JogadorBasico() {
        super(LARGURA_JOGADOR, ALTURA_JOGADOR, VELOCIDADE_JOGADOR);
    }
}
