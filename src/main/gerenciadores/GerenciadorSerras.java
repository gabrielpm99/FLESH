package main.gerenciadores;

import java.util.List;

import main.enums.SerraEnum;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.serras.Serra;

/**
 * Gerenciador especializado nas serras obstáculo do jogo, responsável por movimentá-las
 * e verificar colisões fatais com o jogador.
 */
public class GerenciadorSerras extends Gerenciador<Serra, SerraEnum> {
    /**
     * Constrói o gerenciador de serras e gera as instâncias iniciais no mapa.
     *
     * @param gerador gerador responsável por criar e posicionar as serras
     * @param jogador instância do jogador sujeito à colisão
     * @param mapa mapa onde as serras se deslocam
     */
    public GerenciadorSerras(Gerador<Serra, SerraEnum> gerador, Jogador jogador, Mapa mapa) {
        super(gerador, jogador, mapa);

        this.lista_entidades.addAll(this.gerador.gerar());
    }

    /**
     * Executa o ciclo de atualização das serras a cada tick do jogo.
     */
    @Override
    public void gerenciar() {
        atualizar();
    }

    /**
     * Movimenta cada serra pelo mapa e verifica colisão circular com o jogador.
     */
    @Override
    protected void atualizar() {
        for(Serra serra : this.lista_entidades) {
            serra.movimentar(mapa);

            if(serra.checarColisaoCirculos(serra, this.jogador)) {
                this.matarJogador();
            }
        }
    }

    /**
     * Marca o jogador como morto após colisão com uma serra.
     */
    private void matarJogador() {
        this.jogador.morrer();
    }

    /**
     * Retorna a lista de serras gerenciadas no mapa.
     *
     * @return lista de instâncias de {@link Serra}
     */
    public List<Serra> getListaEntidades() {
        return this.lista_entidades;
    }
}