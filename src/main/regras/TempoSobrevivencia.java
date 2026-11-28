package main.regras;

import config.Configuracoes;

public class TempoSobrevivencia {
    private long tempo_vivo_nanos;

    public TempoSobrevivencia() {
        this.tempo_vivo_nanos = 0;
    }

    public void addTempoVivoNanos(long nanos) {
        if(nanos < 0) {
            throw new IllegalArgumentException("O tempo em nanos não pode ser negativo");
        }

        this.tempo_vivo_nanos += nanos;
    }

    public void resetar() {
        this.tempo_vivo_nanos = 0;
    }

    public double getTempoVivoSegundos() {
        return this.tempo_vivo_nanos / (Configuracoes.NANOS_POR_MS * Configuracoes.MS_POR_SEGUNDO);
    }
}
