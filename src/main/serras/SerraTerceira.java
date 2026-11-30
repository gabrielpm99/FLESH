package main.serras;

import java.util.Random;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Terceira variante de {@link Serra}, caracterizada por variar aleatoriamente
 * sua velocidade entre limites mínimo e máximo quando colide com o mapa.
 */
public class SerraTerceira extends Serra {
    public static final int DIAMETRO_SERRA = 72;
    public static final int ALTURA_SERRA = DIAMETRO_SERRA;
    public static final int LARGURA_SERRA = DIAMETRO_SERRA;
    public static final int VELOCIDADE_MIN_SERRA = 2;
    public static final int VELOCIDADE_MAX_SERRA = 6;


    private final Random randomico_vel;
    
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

    private void sortearVelocidade(){
        this.velocidade = this.randomico_vel.nextInt((VELOCIDADE_MAX_SERRA - VELOCIDADE_MIN_SERRA) + 1) + VELOCIDADE_MIN_SERRA;
    }

    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.ORANGE);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}