package main.serras;

import java.util.Random;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Terceira variante de {@link Serra}, caracterizada por variar aleatoriamente
 * sua velocidade entre limites mínimo e máximo quando colide com o mapa.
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
    
    /**
     * Constrói uma instância de {@code SerraTerceira} com dimensões padrão
     * e velocidade inicial mínima.
     */
    public SerraTerceira() {
        super(LARGURA_SERRA, ALTURA_SERRA, VELOCIDADE_MIN_SERRA);
        this.randomico_vel = new Random();
    }

    /**
     * Sorteia uma nova velocidade quando a movimentação comum detecta uma colisão.
     */
    @Override
    protected void aoColidir() {
        sortearVelocidade();
    }

    /**
     * Sorteia uma nova velocidade inteira entre {@link #VELOCIDADE_MIN_SERRA}
     * e {@link #VELOCIDADE_MAX_SERRA}.
     */
    private void sortearVelocidade(){
        this.velocidade = this.randomico_vel.nextInt((VELOCIDADE_MAX_SERRA - VELOCIDADE_MIN_SERRA) + 1) + VELOCIDADE_MIN_SERRA;
    }

    /**
     * Desenha a serra na cor laranja se ela estiver ativa.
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
        
        g2d.setColor(Color.ORANGE);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}