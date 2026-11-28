package main;

import config.Configuracoes;

public class GameLoop {
    private final Runnable atualizar_estados_jogo;
    private final Runnable atualizar_painel;

    private volatile boolean jogo_rodando;
    private Thread thread_jogo;

    public GameLoop(Runnable atualizar_estados_jogo, Runnable atualizar_painel) {
        if(atualizar_estados_jogo == null) {
            throw new IllegalArgumentException("A função atualizarEstadosJogo não pode ser nula");
        }
        if(atualizar_painel == null) {
            throw new IllegalArgumentException("A função atualizarPainel não pode ser nula");
        }
        
        this.atualizar_estados_jogo = atualizar_estados_jogo;
        this.atualizar_painel = atualizar_painel;

        this.jogo_rodando = false;
    }

    private void executarLoop() {
        long ultimo_tempo_nanos = System.nanoTime();
        double ticks_decorridos = 0;

        while (this.jogo_rodando) {
            long tempo_atual_nanos = System.nanoTime();
            long tempo_decorrido_nanos = tempo_atual_nanos - ultimo_tempo_nanos;
            ultimo_tempo_nanos = tempo_atual_nanos;

            ticks_decorridos += tempo_decorrido_nanos / Configuracoes.NANOS_POR_TICK;

            boolean houve_atualizacao = false;
            while (ticks_decorridos >= 1.0) {
                this.atualizar_estados_jogo.run();
                ticks_decorridos -= 1.0;
                houve_atualizacao = true;
            }

            if (houve_atualizacao) {
                this.atualizar_painel.run();
            }

            long tempo_restante_ms = (long) ((Configuracoes.NANOS_POR_TICK - (System.nanoTime() - ultimo_tempo_nanos)) / Configuracoes.NANOS_POR_MS);
            if (tempo_restante_ms > 1) {
                try {
                    Thread.sleep(tempo_restante_ms - 1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void iniciar() {
        if (this.jogo_rodando) {
            return;
        }

        this.jogo_rodando = true;
        this.thread_jogo = new Thread(this::executarLoop, "GameLoop");
        this.thread_jogo.start();
    }

    public void parar() {
        this.jogo_rodando = false;
    }

    public boolean getJogoRodando() {
        return this.jogo_rodando;
    }
}
