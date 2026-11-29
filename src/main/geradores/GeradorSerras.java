package main.geradores;

import java.util.List;
import java.util.ArrayList;

import main.enums.SerraEnum;
import main.factories.SerraFactory;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.serras.Serra;

/**
 * Gerador responsável por instanciar uma serra de cada variante definida em {@link SerraEnum}
 * e posicioná-la sem colidir inicialmente com o jogador.
 */
public class GeradorSerras extends Gerador<Serra, SerraEnum> {
    private final List<Serra> lista_serras;

    /**
     * Constrói o gerador de serras vinculado ao mapa e ao jogador informados.
     *
     * @param mapa mapa onde as serras serão posicionadas
     * @param jogador jogador utilizado como referência para evitar colisão inicial
     */
    public GeradorSerras(Mapa mapa, Jogador jogador) {
        super(new SerraFactory(), mapa, jogador);

        this.lista_serras = new ArrayList<>();
    }

    /**
     * Instancia e posiciona todas as variantes de serra disponíveis no jogo.
     *
     * @return lista de serras geradas
     */
    @Override 
    public List<Serra> gerar() {
        for(SerraEnum tipo_serra : SerraEnum.values()) {
            Serra serra = this.factory.criar(tipo_serra);
            posicionar(serra);

            this.lista_serras.add(serra);
        }

        return this.lista_serras;
    }

    /**
     * Inicializa a serra dentro dos limites do mapa garantindo ausência
     * de colisão inicial com o jogador.
     *
     * @param serra instância de serra a ser posicionada
     */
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