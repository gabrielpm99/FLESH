package main.geradores;

import java.util.List;
import java.util.ArrayList;

import main.enums.SerraEnum;
import main.factories.SerraFactory;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.serras.Serra;

public class GeradorSerras extends Gerador<Serra, SerraEnum> {
    private final List<Serra> lista_serras;

    public GeradorSerras(Mapa mapa, Jogador jogador) {
        super(new SerraFactory(), mapa, jogador);

        this.lista_serras = new ArrayList<>();
    }

    @Override 
    public List<Serra> gerar() {
        for(SerraEnum tipo_serra : SerraEnum.values()) {
            Serra serra = this.factory.criar(tipo_serra);
            posicionar(serra);

            this.lista_serras.add(serra);
        }

        return this.lista_serras;
    }

    @Override 
    public void posicionar(Serra serra) {
        do {
            serra.inicializar(this.mapa.getCoordX(), 
                              this.mapa.getCoordY(), 
                              this.mapa.getLargura(), 
                              this.mapa.getAltura()
            );
        } while(serra.checarColisaoCirculos(serra, this.jogador));
    }
}
