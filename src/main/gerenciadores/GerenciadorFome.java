package main.gerenciadores;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.regras.Fome;

public class GerenciadorFome {
    private final Fome fome;
    private final Jogador jogador;

    public GerenciadorFome(Fome fome, Jogador jogador) {
        if(fome == null) {
            throw new IllegalArgumentException("A instância de fome não pode ser nula");
        }
        if(jogador == null) {
            throw new IllegalArgumentException("A instância de jogador não pode ser nula");
        }

        this.fome = fome;
        this.jogador = jogador;
    }

    public void gerenciar() {
        atualizar();
    }

    protected void atualizar() {
        this.fome.addTempoFomeDecorridoNanos((long) Configuracoes.NANOS_POR_TICK);

        long tempo_morte_fome_nanos = this.fome.getTempoMorteFomeMs() * Configuracoes.NANOS_POR_MS;

        if(this.fome.getTempoFomeDecorridoNanos() >= tempo_morte_fome_nanos) {
            this.jogador.morrer();
        }
    }
}
