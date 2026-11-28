package main.gerenciadores;

import main.enums.SerraEnum;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.serras.Serra;

public class GerenciadorSerras extends Gerenciador<Serra, SerraEnum> {
    public GerenciadorSerras(Gerador<Serra, SerraEnum> gerador, Jogador jogador, Mapa mapa) {
        super(gerador, jogador, mapa);

        this.lista_entidades.addAll(this.gerador.gerar());
    }

    @Override
    public void gerenciar() {
        atualizar();
    }

    @Override
    protected void atualizar() {
        for(Serra serra : this.lista_entidades) {
            serra.movimentar(mapa);

            if(serra.checarColisaoCirculos(serra, this.jogador)) {
                this.matarJogador();
            }
        }
    }

    private void matarJogador() {
        this.jogador.morrer();
    }
}
