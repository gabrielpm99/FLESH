package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

import main.entidades.Entidade;
import main.mapas.Mapa;

public abstract class Serra extends Entidade {
    protected final Random randomico;

    protected int direcao_eixo_x;
    protected int direcao_eixo_y;


    public Serra(int largura, int altura, int velocidade) {
        super(largura, altura, velocidade);

        this.randomico = new Random();
    }


    /**
     * Movimenta a serra nos eixos X e Y em passos de um pixel, invertendo a
     * direção do eixo correspondente quando houver colisão com o mapa.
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
    }

    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.BLACK);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}
