package main.serras;

import main.mapas.Mapa;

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
     * Movimenta a serra pelo mapa, invertendo o eixo da colisão e sorteando
     * um novo sentido no eixo perpendicular ao atingir os limites da arena.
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
            sortearDirecaoEixoY();
            this.coord_x += (this.velocidade * this.direcao_eixo_x);
        }

        this.coord_y += (this.velocidade * this.direcao_eixo_y);
        if(mapa.checarColisaoRetangulo(this)) {
            this.direcao_eixo_y *= -1;
            sortearDirecaoEixoX();
            this.coord_y += (this.velocidade * this.direcao_eixo_y);
        }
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
     * Desenha a serra na cor cinza-claro no contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.lightGray);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
    
}