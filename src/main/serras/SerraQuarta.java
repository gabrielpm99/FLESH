package main.serras;

import java.awt.Color;
import java.awt.Graphics2D;

public class SerraQuarta extends Serra {
    public static final int DIAMETRO_SERRA = 88;
    public static final int ALTURA_SERRA = DIAMETRO_SERRA;
    public static final int LARGURA_SERRA = DIAMETRO_SERRA;
    public static final int VELOCIDADE_SERRA = -2;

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

    @Override
    protected void aoColidirEixoY() {
        super.aoColidirEixoY();
        sortearDirecaoEixoX();
    }

    private void sortearDirecaoEixoX(){
        this.direcao_eixo_x = this.randomico.nextBoolean() ? 1 : -1;
    }

    private void sortearDirecaoEixoY(){
        this.direcao_eixo_y = this.randomico.nextBoolean() ? 1 : -1;
    }

    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        g2d.setColor(Color.lightGray);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
    
}
