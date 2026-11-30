package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Quarta variante de {@link Serra}, caracterizada por sortear aleatoriamente
 * a direção do eixo perpendicular sempre que colide com uma borda do mapa.
 */
public class SerraQuarta extends Serra {
    /** Diâmetro padrão da quarta serra em pixels. */
    public static final int DIAMETRO_SERRA = 88;

    /** Altura padrão da quarta serra em pixels. */
    public static final int ALTURA_SERRA = DIAMETRO_SERRA;

    /** Largura padrão da quarta serra em pixels. */
    public static final int LARGURA_SERRA = DIAMETRO_SERRA;

    /** Velocidade base da quarta serra em pixels por tick. */
    public static final int VELOCIDADE_SERRA = -2;

    /**
     * Constrói uma instância de {@code SerraQuarta} com suas dimensões e velocidade padrão.
     */
    public SerraQuarta() {
        super(LARGURA_SERRA, ALTURA_SERRA, VELOCIDADE_SERRA);
    }
    
    /**
     * Sorteia um novo sentido no eixo perpendicular a cada colisão.
     */
    @Override
    protected void aoColidirEixoX() {
        super.aoColidirEixoX();
        sortearDirecaoEixoY();
    }

    /**
     * Sorteia um novo sentido no eixo X após uma colisão no eixo Y.
     */
    @Override
    protected void aoColidirEixoY() {
        super.aoColidirEixoY();
        sortearDirecaoEixoX();
    }

    /**
     * Sorteia aleatoriamente o sentido de deslocamento no eixo X ({@code 1} ou {@code -1}).
     */
    private void sortearDirecaoEixoX(){
        this.direcao_eixo_x = this.randomico.nextBoolean() ? 1 : -1;
    }

    /**
     * Sorteia aleatoriamente o sentido de deslocamento no eixo Y ({@code 1} ou {@code -1}).
     */
    private void sortearDirecaoEixoY(){
        this.direcao_eixo_y = this.randomico.nextBoolean() ? 1 : -1;
    }

    /**
     * Desenha a serra na cor cinza-claro se ela estiver ativa.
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
        
        g2d.setColor(Color.lightGray);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
    
}