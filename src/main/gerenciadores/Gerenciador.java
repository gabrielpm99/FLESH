package main.gerenciadores;

import java.util.ArrayList;
import java.util.List;

import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;

/**
 * Classe abstrata base para gerenciadores de coleções de entidades do jogo,
 * coordenando atualização, reposicionamento e acesso às instâncias ativas.
 *
 * @param <Instancia> tipo concreto da entidade gerenciada
 * @param <Tipo> tipo identificador utilizado pelo gerador associado
 */
public abstract class Gerenciador<Instancia, Tipo>{
    protected final Gerador<Instancia, Tipo> gerador;
    protected final Jogador jogador;
    protected final Mapa mapa;
    
    protected final List<Instancia> lista_entidades;

    /**
     * Constrói o gerenciador vinculando o gerador de entidades, o jogador e o mapa da partida.
     *
     * @param gerador gerador responsável por criar e posicionar as entidades
     * @param jogador instância do jogador utilizada como referência nas regras de interação
     * @param mapa mapa onde as entidades operam
     * @throws IllegalArgumentException se {@code gerador}, {@code jogador} ou {@code mapa} forem nulos
     */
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

    /**
     * Executa o ciclo principal de gerenciamento das entidades a cada tick.
     */
    public abstract void gerenciar();

    /**
     * Atualiza o estado individual de cada entidade gerenciada.
     */
    protected abstract void atualizar();

    /**
     * Reposiciona todas as entidades gerenciadas utilizando o gerador associado.
     */
    public void resetar() {
        for(Instancia entidade : this.lista_entidades) {
            this.gerador.posicionar(entidade);
        }
    }

    /**
     * Retorna a lista de entidades atualmente controladas por este gerenciador.
     *
     * @return lista de instâncias gerenciadas
     */
    public List<Instancia> getListaEntidades() {
        return this.lista_entidades;
    }
}