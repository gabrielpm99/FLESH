package main.mapas;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import interfaces.Colidivel;
import interfaces.Desenhavel;
import main.entidades.Entidade;

public abstract class Mapa implements Colidivel, Desenhavel {
    private final int largura;
    private final int altura;

    private int coord_x;
    private int coord_y;

    public Mapa(int largura, int altura) {
        if(largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("A largura e altura do mapa devem ser valores positivos");
        }

        this.largura = largura;
        this.altura = altura;
    }

    public void inicializar(int largura_janela, int altura_janela) {
        this.coord_x = (largura_janela - this.largura) / 2;
        this.coord_y = (altura_janela - this.altura) / 2;
    }

    @Override
    public boolean checarColisaoRetangulo(Entidade entidade) {
        if(entidade == null) {
            throw new IllegalArgumentException("A entidade colidível não pode ser nula");
        }

        return !((this.getArea()).contains(entidade.getCoordX(), entidade.getCoordY(), entidade.getLargura(), entidade.getAltura()));
    }


    @Override
    public Rectangle getArea() {
        return new Rectangle(this.coord_x, this.coord_y, this.largura, this.altura);
    }

    public int getCoordX() {
        return this.coord_x;
    }

    public int getCoordY() {
        return this.coord_y;
    }

    public int getLargura() {
        return this.largura;
    }

    public int getAltura() {
        return this.altura;
    }


    @Override
    public void desenhar(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.drawRect(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}
