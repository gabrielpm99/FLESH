package config;

/**
 * Classe utilitária final que centraliza as constantes globais de configuração,
 * dimensões de janela, temporização e parâmetros iniciais do jogo.
 */
public final class Configuracoes {
    /** Largura padrão da janela do jogo em pixels. */
    public static final int LARGURA_JANELA = 1366;

    /** Altura padrão da janela do jogo em pixels. */
    public static final int ALTURA_JANELA = 768;

    /** Taxa de atualização alvo do loop principal em quadros por segundo (FPS). */
    public static final int FPS_ALVO = 60;

    /** Quantidade de nanossegundos contidos em um milissegundo. */
    public static final long NANOS_POR_MS = 1_000_000L;

    /** Quantidade de nanossegundos contidos em um segundo. */
    public static final long NANOS_POR_SEGUNDO = 1_000_000_000L;

    /** Duração alvo de cada tick de atualização da lógica em nanossegundos. */
    public static final double NANOS_POR_TICK = 1_000_000_000.0 / FPS_ALVO;

    /** Quantidade de milissegundos contidos em um segundo. */
    public static final double MS_POR_SEGUNDO = 1000.0;

    /** Quantidade inicial de monstros gerados na partida. */
    public static final int QUANTIDADE_MONSTROS = 5;
}