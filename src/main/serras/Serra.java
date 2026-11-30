package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

import config.Configuracoes;
import main.entidades.Entidade;
import main.mapas.Mapa;

/**
 * Classe abstrata base para as serras obstáculo do jogo, definindo movimentação
 * diagonal com ricochete nas bordas do mapa, posicionamento inicial nas laterais
 * e renderização padrão.
 */
public abstract class Serra extends Entidade {
    /** Intervalo de espera antes de cada serra começar a se mover, em nanossegundos. */
    public static final long DELAY_MOVIMENTO_SERRA_NANOS = 500_000_000L;

    protected final Random randomico;

    protected int direcao_eixo_x;
    protected int direcao_eixo_y;

    /** Indica se a serra já foi ativada para aparecer e se movimentar. */
    protected boolean esta_ativa;

    /** Tempo acumulado do atraso inicial de movimento, em nanossegundos. */
    private long tempo_decorrido_delay_serra;


    /**
     * Constrói uma serra com as dimensões e velocidade especificadas.
     *
     * @param largura largura da serra em pixels
     * @param altura altura da serra em pixels
     * @param velocidade velocidade de deslocamento em pixels por tick
     */
    public Serra(int largura, int altura, int velocidade) {
        super(largura, altura, velocidade);

        this.randomico = new Random();
        this.esta_ativa = false;
    }


    /**
     * Move a serra em passos de um pixel nos dois eixos, até completar sua
     * velocidade em pixels por tick ou encontrar uma colisão; então atualiza
     * as direções e executa o comportamento específico de colisão.
     *
     * @param mapa mapa que delimita a área de movimentação da serra
     * @throws IllegalArgumentException se {@code mapa} for nulo
     */
    @Override
    public void movimentar(Mapa mapa) {
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        long passos = Math.abs((long) this.velocidade);
        int sentido_velocidade = Integer.signum(this.velocidade);
        boolean colidiu = false;

        for(long passo = 0; passo < passos; passo++) {
            int deslocamento = sentido_velocidade * this.direcao_eixo_x;
            this.coord_x += deslocamento;
            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_x -= deslocamento;
                aoColidirEixoX();
                colidiu = true;
                break;
            }
        }

        for(long passo = 0; passo < passos; passo++) {
            int deslocamento = sentido_velocidade * this.direcao_eixo_y;
            this.coord_y += deslocamento;
            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_y -= deslocamento;
                aoColidirEixoY();
                colidiu = true;
                break;
            }
        }

        if(colidiu) {
            aoColidir();
        }
    }

    /**
     * Ativa a serra para que possa ser desenhada e atualizada pelo gerenciador.
     */
    public void ativar() {
        this.esta_ativa = true;
    }

    /**
     * Desativa a serra para que deixe de ser desenhada.
     */
    public void desativar() {
        this.esta_ativa = false;
    }

    /**
     * Inverte a direção horizontal ao colidir.
     */
    protected void aoColidirEixoX() {
        this.direcao_eixo_x *= -1;
    }

    /**
     * Inverte a direção vertical ao colidir.
     */
    protected void aoColidirEixoY() {
        this.direcao_eixo_y *= -1;
    }

    /**
     * Executa o comportamento adicional da serra após uma ou mais colisões no tick.
     */
    protected void aoColidir() {}

    /**
     * Inicializa a serra em uma das bordas verticais (esquerda ou direita) do mapa,
     * em altura aleatória e com direções iniciais sorteadas nos eixos X e Y.
     * A serra fica desativada e seu atraso inicial é zerado.
     *
     * @param coord_x_mapa coordenada X inicial da área útil do mapa
     * @param coord_y_mapa coordenada Y inicial da área útil do mapa
     * @param largura_mapa largura total da área útil do mapa em pixels
     * @param altura_mapa altura total da área útil do mapa em pixels
     */
    public void inicializar(int coord_x_mapa, int coord_y_mapa, int largura_mapa, int altura_mapa) {
        this.coord_y = ((coord_y_mapa + 1) + (this.randomico.nextInt((altura_mapa - this.altura) - 1)));

        if(this.randomico.nextBoolean()) {
            this.coord_x = coord_x_mapa;
        } else {
            this.coord_x = ((coord_x_mapa + largura_mapa) - this.largura);
        }

        this.direcao_eixo_x = this.randomico.nextBoolean() ? 1 : -1;
        this.direcao_eixo_y = this.randomico.nextBoolean() ? 1 : -1;

        this.esta_ativa = false;
        this.tempo_decorrido_delay_serra = 0;
    }

    /**
     * Verifica se o atraso inicial de movimento ainda não foi concluído.
     *
     * @return {@code true} se o tempo acumulado for menor que
     *         {@link #DELAY_MOVIMENTO_SERRA_NANOS}; caso contrário, {@code false}
     */
    public boolean checarDelaySerra() {
        return (this.tempo_decorrido_delay_serra < DELAY_MOVIMENTO_SERRA_NANOS);
    }

    /**
     * Soma ao atraso acumulado a duração de um tick, em nanossegundos.
     */
    public void addTempoDecorridoDelaySerra() {
        this.tempo_decorrido_delay_serra += Configuracoes.NANOS_POR_TICK;
    }

    /**
     * Retorna o tempo acumulado do atraso inicial de movimento.
     *
     * @return atraso decorrido em nanossegundos
     */
    public long getTempoDecorridoDelaySerra() {
        return this.tempo_decorrido_delay_serra;
    }

    /**
     * Desenha a representação circular padrão se a serra estiver ativa.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }

        if(!(this.esta_ativa)) {
            return;
        }

        g2d.setColor(Color.BLACK);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}