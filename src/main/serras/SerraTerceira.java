package main.serras;

import java.util.Random;

import java.awt.Color;
import java.awt.Graphics2D;

import main.mapas.Mapa;

/**
 * Terceira variante de {@link Serra}, caracterizada por variar aleatoriamente
 * sua velocidade entre limites mínimo e máximo a cada colisão com as bordas do mapa.
 */
public class SerraTerceira extends Serra {
    /** Diâmetro padrão da terceira serra em pixels. */
    public static final int DIAMETRO_SERRA = 72;

    /** Altura padrão da terceira serra em pixels. */
    public static final int ALTURA_SERRA = DIAMETRO_SERRA;

    /** Largura padrão da terceira serra em pixels. */
    public static final int LARGURA_SERRA = DIAMETRO_SERRA;

    /** Velocidade mínima assumida pela terceira serra em pixels por tick. */
    public static final int VELOCIDADE_MIN_SERRA = 2;

    /** Velocidade máxima assumida pela terceira serra em pixels por tick. */
    public static final int VELOCIDADE_MAX_SERRA = 6;


    private final Random randomico_vel;
    private int velocidade = VELOCIDADE_MIN_SERRA;
    
    /**
     * Constrói uma instância de {@code SerraTerceira} com dimensões padrão
     * e velocidade inicial mínima.
     */
    public SerraTerceira() {
        super(LARGURA_SERRA, ALTURA_SERRA, VELOCIDADE_MIN_SERRA);
        this.randomico_vel = new Random();
    }

    /**
     * Movimenta a serra pelo mapa, invertendo a direção e sorteando uma nova velocidade
     * sempre que houver colisão com as bordas da área jogável.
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
            sortearVelocidade();
            this.coord_x += (this.velocidade * this.direcao_eixo_x);
        }

        this.coord_y += (this.velocidade * this.direcao_eixo_y);
        if(mapa.checarColisaoRetangulo(this)) {
            this.direcao_eixo_y *= -1;
            sortearVelocidade();
            this.coord_y += (this.velocidade * this.direcao_eixo_y);
        }
    }

    /**
     * Sorteia uma nova velocidade inteira entre {@link #VELOCIDADE_MIN_SERRA}
     * e {@link #VELOCIDADE_MAX_SERRA}.
     */
    private void sortearVelocidade(){
        this.velocidade = this.randomico_vel.nextInt((VELOCIDADE_MAX_SERRA - VELOCIDADE_MIN_SERRA) + 1) + VELOCIDADE_MIN_SERRA;
    }

    /**
     * Desenha a serra na cor laranja no contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.ORANGE);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}