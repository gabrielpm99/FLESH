package main.geradores;

import java.util.ArrayList;
import java.util.List;

import config.Configuracoes;
import main.enums.MonstroEnum;
import main.factories.MonstroFactory;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.monstros.Monstro;

public class GeradorMonstros extends Gerador<Monstro, MonstroEnum> {
    private final List<Monstro> lista_monstros;

    public GeradorMonstros(Mapa mapa, Jogador jogador) {
        super(new MonstroFactory(), mapa, jogador);

        this.lista_monstros = new ArrayList<>();
    }

    @Override
    public List<Monstro> gerar() {
        for(int i = 0; i < Configuracoes.QUANTIDADE_MONSTROS; i++) {
            Monstro monstro = this.factory.criar(MonstroEnum.BASICO);
            posicionar(monstro);

            this.lista_monstros.add(monstro);
        }

        return this.lista_monstros;
    }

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
