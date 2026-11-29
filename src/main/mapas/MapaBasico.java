package main.mapas;

/**
 * Implementação concreta padrão de {@link Mapa} com arena quadrada de dimensões fixas.
 */
public class MapaBasico extends Mapa {
    /** Largura padrão do mapa básico em pixels. */
    public static final int LARGURA_MAPA = 600;

    /** Altura padrão do mapa básico em pixels. */
    public static final int ALTURA_MAPA = 600;

    /**
     * Constrói um mapa básico utilizando as dimensões padrão definidas na classe.
     */
    public MapaBasico() {
        super(LARGURA_MAPA, ALTURA_MAPA);
    }
}