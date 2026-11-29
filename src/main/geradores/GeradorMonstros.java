package main.geradores;

import java.util.ArrayList;
import java.util.List;

import config.Configuracoes;
import main.enums.MonstroEnum;
import main.factories.MonstroFactory;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.monstros.Monstro;

/**
 * Gerador responsável por instanciar e posicionar os monstros no mapa
 * sem sobreposição inicial com o jogador.
 */
public class GeradorMonstros extends Gerador<Monstro, MonstroEnum> {
    private final List<Monstro> lista_monstros;

    /**
     * Constrói o gerador de monstros associado ao mapa e ao jogador informados.
     *
     * @param mapa mapa onde os monstros serão posicionados
     * @param jogador jogador utilizado como referência para evitar colisão inicial
     */
    public GeradorMonstros(Mapa mapa, Jogador jogador) {
        super(new MonstroFactory(), mapa, jogador);

        this.lista_monstros = new ArrayList<>();
    }

    /**
     * Cria a quantidade configurada de monstros básicos e os posiciona na área jogável.
     *
     * @return lista de monstros gerados
     */
    @Override
    public List<Monstro> gerar() {
        for(int i = 0; i < Configuracoes.QUANTIDADE_MONSTROS; i++) {
            Monstro monstro = this.factory.criar(MonstroEnum.BASICO);
            posicionar(monstro);

            this.lista_monstros.add(monstro);
        }

        return this.lista_monstros;
    }

    /**
     * Inicializa o monstro em uma posição aleatória válida dentro do mapa
     * que não colida com o jogador.
     *
     * @param monstro instância de monstro a ser posicionada
     */
    @Override
    public void posicionar(Monstro monstro) {
        do {
            monstro.inicializar(this.mapa.getCoordX(), 
                                this.mapa.getCoordY(), 
                                this.mapa.getLargura(),
                                this.mapa.getAltura()
            );
        } while(monstro.checarColisaoCirculos(monstro, this.jogador));
    }
}