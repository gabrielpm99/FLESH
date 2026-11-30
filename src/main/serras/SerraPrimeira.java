package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Primeira variante de {@link Serra}, caracterizada por ser a de maior diâmetro,
 * velocidade constante e renderização na cor verde.
 */
public class SerraPrimeira extends Serra {
    /** Diâmetro padrão da primeira serra em pixels. */
    public static final int DIAMETRO_SERRA = 136;

    /** Altura padrão da primeira serra em pixels. */
    public static final int ALTURA_SERRA = DIAMETRO_SERRA;

    /** Largura padrão da primeira serra em pixels. */
    public static final int LARGURA_SERRA = DIAMETRO_SERRA;

    /** Velocidade constante da primeira serra em pixels por tick. */
    public static final int VELOCIDADE_SERRA = 3;

    
    /**
     * Constrói uma instância de {@code SerraPrimeira} com suas dimensões e velocidade padrão.
     */
    public SerraPrimeira() {
        super(LARGURA_SERRA, ALTURA_SERRA, VELOCIDADE_SERRA);
    }

    /**
     * Desenha a serra na cor verde se ela estiver ativa.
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
        
        g2d.setColor(Color.GREEN);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}