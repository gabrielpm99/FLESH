package main.gerenciadores;

import config.Configuracoes;
import main.jogadores.Jogador;
import main.regras.TempoSobrevivencia;

public class GerenciadorTempoSobrevivencia {
    private final TempoSobrevivencia tempo_sobrevivencia;
    private final Jogador jogador;

    public GerenciadorTempoSobrevivencia(TempoSobrevivencia tempo_sobrevivencia, Jogador jogador) {
        if(tempo_sobrevivencia == null) {
            throw new IllegalArgumentException("A instância de tempo_sobrevivencia não pode ser nula");
        }
        if(jogador == null) {
            throw new IllegalArgumentException("A instância de jogador não pode ser nula");
        }

        this.tempo_sobrevivencia = tempo_sobrevivencia;
        this.jogador = jogador;
    }

    public void gerenciar() {
        if(!(this.jogador.getEstaVivo())) {
            return;
        }

        this.tempo_sobrevivencia.addTempoVivoNanos((long) Configuracoes.NANOS_POR_TICK);
    }

    public void resetar() {
        this.tempo_sobrevivencia.resetar();
    }
}
