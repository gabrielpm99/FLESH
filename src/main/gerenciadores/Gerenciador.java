package main.gerenciadores;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import interfaces.Desenhavel;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;

public abstract class Gerenciador<Instancia, Tipo>{
    protected final Gerador<Instancia, Tipo> gerador;
    protected final Jogador jogador;
    protected final Mapa mapa;
    
    protected final List<Instancia> lista_entidades;

    public Gerenciador(Gerador<Instancia, Tipo> gerador, Jogador jogador, Mapa mapa) {
        if(gerador == null) {
            throw new IllegalArgumentException("A instância de gerador não pode ser nula");
        }
        if(jogador == null) {
            throw new IllegalArgumentException("A instância de jogador não pode ser nula");
        }
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        this.gerador = gerador;
        this.jogador = jogador;
        this.mapa = mapa;
        this.lista_entidades = new ArrayList<>();
    }

    public abstract void gerenciar();

    protected abstract void atualizar();

    public void resetar() {
        for(Instancia entidade : this.lista_entidades) {
            this.gerador.posicionar(entidade);
        }
    }

    public List<Instancia> getListaEntidades() {
        return this.lista_entidades;
    }
}
