package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

import main.entidades.Entidade;
import main.mapas.Mapa;

/**
 * Classe abstrata base para as serras obstáculo do jogo, definindo movimentação
 * diagonal com ricochete nas bordas do mapa, posicionamento inicial nas laterais
 * e renderização padrão.
 */
public abstract class Serra extends Entidade {
    protected final Random randomico;

    protected int direcao_eixo_x;
    protected int direcao_eixo_y;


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
    }


    /**
     * Movimenta a serra nos eixos X e Y, invertendo a direção do respectivo eixo
     * sempre que houver colisão com os limites do mapa.
     *
     * @param mapa mapa que delimita a área de movimentação da serra
     * @throws IllegalArgumentException se {@code mapa} for nulo
     */
    @Override
    public void movimentar(Mapa mapa) {
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        this.coord_x += (this.velocidade * this.direcao_eixo_x);
        if(mapa.checarColisaoRetangulo(this)) {
            this.direcao_eixo_x *= -1;
            this.coord_x += (this.velocidade * this.direcao_eixo_x);
        }

        this.coord_y += (this.velocidade * this.direcao_eixo_y);
        if(mapa.checarColisaoRetangulo(this)) {
            this.direcao_eixo_y *= -1;
            this.coord_y += (this.velocidade * this.direcao_eixo_y);
        }
    }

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

    /**
     * Desenha a representação circular padrão da serra no contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.BLACK);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}