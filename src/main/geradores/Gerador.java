package main.geradores;

import java.util.List;

import interfaces.Factory;
import main.jogadores.Jogador;
import main.mapas.Mapa;

public abstract class Gerador<Instancia, Tipo> {
    protected final Factory<Instancia, Tipo> factory;
    protected final Mapa mapa;
    protected final Jogador jogador;

    public Gerador(Factory<Instancia, Tipo> factory, Mapa mapa, Jogador jogador) {
        this.factory = factory;
        this.mapa = mapa;
        this.jogador = jogador;
    }

    public abstract List<Instancia> gerar();

    public abstract void posicionar(Instancia instancia);
}
