package main.jogadores;

import main.entidades.Entidade;
import main.mapas.Mapa;

import java.awt.Color;
import java.awt.Graphics2D;

public abstract class Jogador extends Entidade {
    private volatile boolean movimentou_primeira_vez;

    private volatile boolean esta_vivo;

    private volatile boolean movimentando_cima;
    private volatile boolean movimentando_baixo;
    private volatile boolean movimentando_esquerda;
    private volatile boolean movimentando_direita;

    public Jogador(int largura, int altura, int velocidade) {
        super(largura, altura, velocidade);

        this.esta_vivo = true;

        this.movimentando_cima = false;
        this.movimentando_baixo = false;
        this.movimentando_esquerda = false;
        this.movimentando_direita = false;
    }


    @Override
    public void movimentar(Mapa mapa) {
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        boolean movimentando_vertical = (this.movimentando_cima != this.movimentando_baixo);
        boolean movimentando_horizontal = (this.movimentando_esquerda != this.movimentando_direita);

        int passo_movimento = this.velocidade;
        if(movimentando_vertical && movimentando_horizontal) {
            passo_movimento = (int) Math.round(this.velocidade / Math.sqrt(2));
        }

        if(this.movimentando_cima) {
            this.coord_y -= passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_y = mapa.getCoordY();
            }
        }

        if(this.movimentando_baixo) {
            this.coord_y += passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_y = ((mapa.getCoordY() + mapa.getAltura()) - this.altura);
            }
        }

        if(this.movimentando_esquerda) {
            this.coord_x -= passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_x = mapa.getCoordX();
            }
        }

        if(this.movimentando_direita) {
            this.coord_x += passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_x = ((mapa.getCoordX() + mapa.getLargura()) - this.largura);
            }
        }


        if(!(this.movimentou_primeira_vez) && (movimentando_horizontal || movimentando_vertical)) {
            this.movimentou_primeira_vez = true;
        }
    }

    public void inicializar(Mapa mapa) {
        this.coord_x = (mapa.getCoordX() + ((mapa.getLargura() - this.largura) / 2));
        this.coord_y = (mapa.getCoordY() + ((mapa.getAltura() - this.altura) / 2));

        this.esta_vivo = true;
        this.movimentou_primeira_vez = false;
        limparMovimento();
    }

    public void morrer() {
        this.esta_vivo = false;
    }

    public void limparMovimento() {
        this.movimentando_cima = false;
        this.movimentando_baixo = false;
        this.movimentando_esquerda = false;
        this.movimentando_direita = false;
    }

    public void moverParaCima(boolean pode_mover) {
        this.movimentando_cima = pode_mover;
    }

    public void moverParaBaixo(boolean pode_mover) {
        this.movimentando_baixo = pode_mover;
    }

    public void moverParaEsquerda(boolean pode_mover) {
        this.movimentando_esquerda = pode_mover;
    }

    public void moverParaDireita(boolean pode_mover) {
        this.movimentando_direita = pode_mover;
    }

    public boolean getEstaVivo() {
        return this.esta_vivo;
    }

    public boolean getMovimentouPrimeiraVez() {
        return this.movimentou_primeira_vez;
    }

    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }

        g2d.setColor(Color.BLUE);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}