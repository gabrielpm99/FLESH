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
