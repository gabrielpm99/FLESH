package main;

import config.Configuracoes;

/**
 * Controla o ciclo principal de execução do jogo em uma thread dedicada,
 * gerenciando o intervalo fixo de atualização de lógica (ticks) e a renderização.
 */
public class GameLoop {
    private final Runnable atualizar_estados_jogo;
    private final Runnable atualizar_painel;

    private volatile boolean jogo_rodando;
    private Thread thread_jogo;

    /**
     * Constrói o controlador do loop do jogo com as rotinas de atualização e renderização.
     *
     * @param atualizar_estados_jogo rotina executada a cada tick para atualizar a lógica da partida
     * @param atualizar_painel rotina executada para solicitar a repintura da interface gráfica
     * @throws IllegalArgumentException se {@code atualizar_estados_jogo} ou {@code atualizar_painel} forem nulos
     */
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

    /**
     * Executa o laço contínuo de temporização baseado em {@link Configuracoes#NANOS_POR_TICK},
     * acumulando ticks decorridos e sincronizando a taxa de quadros.
     */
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

    /**
     * Inicia a thread de execução do loop caso ela ainda não esteja ativa.
     */
    public void iniciar() {
        if (this.jogo_rodando) {
            return;
        }

        this.jogo_rodando = true;
        this.thread_jogo = new Thread(this::executarLoop, "GameLoop");
        this.thread_jogo.start();
    }

    /**
     * Sinaliza a interrupção do loop principal do jogo.
     */
    public void parar() {
        this.jogo_rodando = false;
    }

    /**
     * Indica se o loop do jogo está atualmente em execução.
     *
     * @return {@code true} se o loop estiver ativo; {@code false} caso contrário
     */
    public boolean getJogoRodando() {
        return this.jogo_rodando;
    }
}