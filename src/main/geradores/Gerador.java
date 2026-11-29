package main.geradores;

import java.util.List;

import interfaces.Factory;
import main.jogadores.Jogador;
import main.mapas.Mapa;

/**
 * Classe abstrata base para geradores de entidades do jogo, integrando uma {@link Factory}
 * aos limites do {@link Mapa} e à posição do {@link Jogador}.
 *
 * @param <Instancia> tipo concreto da entidade gerada
 * @param <Tipo> tipo identificador utilizado pela fábrica para criação das instâncias
 */
public abstract class Gerador<Instancia, Tipo> {
    protected final Factory<Instancia, Tipo> factory;
    protected final Mapa mapa;
    protected final Jogador jogador;

    /**
     * Constrói o gerador com a fábrica e as referências espaciais da partida.
     *
     * @param factory fábrica responsável por instanciar os objetos
     * @param mapa mapa utilizado como referência espacial para geração
     * @param jogador jogador utilizado como referência para evitar colisões no posicionamento
     */
    public Gerador(Factory<Instancia, Tipo> factory, Mapa mapa, Jogador jogador) {
        this.factory = factory;
        this.mapa = mapa;
        this.jogador = jogador;
    }

    /**
     * Gera e posiciona o conjunto inicial de entidades.
     *
     * @return lista contendo as instâncias criadas
     */
    public abstract List<Instancia> gerar();

    /**
     * Define ou reinicia a posição de uma instância específica no mapa.
     *
     * @param instancia entidade a ser posicionada
     */
    public abstract void posicionar(Instancia instancia);
}