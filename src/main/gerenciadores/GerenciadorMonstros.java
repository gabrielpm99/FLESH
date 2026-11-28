package main.gerenciadores;

import config.Configuracoes;
import main.enums.MonstroEnum;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.monstros.Monstro;
import main.regras.Consumo;
import main.regras.Fome;

public class GerenciadorMonstros extends Gerenciador<Monstro, MonstroEnum> {
    private final Consumo consumo;
    private final Fome fome;

    public GerenciadorMonstros(Gerador<Monstro, MonstroEnum> gerador, Jogador jogador, Mapa mapa, Consumo consumo, Fome fome) {
        super(gerador, jogador, mapa);

        if(consumo == null) {
            throw new IllegalArgumentException("A instância de consumo não pode ser nula");
        }
        if(fome == null) {
            throw new IllegalArgumentException("A instância de fome não pode ser nula");
        }

        this.consumo = consumo;
        this.fome = fome;

        this.lista_entidades.addAll(this.gerador.gerar());
    }

    @Override
    public void gerenciar() {
        this.atualizar();
        this.respawnar();
    }

    @Override
    protected void atualizar() {
        for(Monstro monstro : this.lista_entidades) {
            if(!monstro.getEstaVivo()) {
                continue;
            }

            monstro.fugir(this.jogador);
            monstro.movimentar(this.mapa);
            if(monstro.checarColisaoCirculos(monstro, this.jogador)) {
                this.consumo.consumir();
                this.fome.saciarFome();

                monstro.morrer();
            }
        }
    }

    private void respawnar() {
        for(Monstro monstro : this.lista_entidades) {
            if(monstro.getEstaVivo()) {
                continue;
            }

            long tempo_respawn_nanos = monstro.getTempoRespawnMs() * Configuracoes.NANOS_POR_MS;

            monstro.addTempoRespawnDecorridoNanos((long) Configuracoes.NANOS_POR_TICK);

            if(monstro.getTempoRespawnDecorridoNanos() >= tempo_respawn_nanos) {
                this.gerador.posicionar(monstro);
            }
        }
    }
}
