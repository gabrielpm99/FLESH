package main.entidades;

import java.awt.Shape;
import java.awt.geom.Ellipse2D;

import interfaces.Colidivel;
import interfaces.Desenhavel;
import main.mapas.Mapa;

/**
 * Classe abstrata base para todas as entidades dinâmicas do jogo (jogador, monstros e serras),
 * fornecendo propriedades espaciais, velocidade, área de colisão elíptica e posicionamento inicial.
 */
public abstract class Entidade implements Colidivel, Desenhavel {
    protected final int largura;
    protected final int altura;

    protected int coord_x;
    protected int coord_y;
    protected int velocidade;


    /**
     * Constrói uma entidade com dimensões e velocidade base especificadas.
     *
     * @param largura largura da entidade em pixels
     * @param altura altura da entidade em pixels
     * @param velocidade velocidade base de deslocamento em pixels por tick
     * @throws IllegalArgumentException se {@code largura} ou {@code altura} forem menores ou iguais a zero
     */
    public Entidade(int largura, int altura, int velocidade) {
        if(largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("A largura e altura devem ser positivas");
        }
        
        this.largura = largura;
        this.altura = altura;
        this.velocidade = velocidade;
    }


    /**
     * Atualiza a posição da entidade no mapa de acordo com sua regra de movimentação.
     *
     * @param mapa mapa que define os limites e o contexto espacial da movimentação
     */
    public abstract void movimentar(Mapa mapa);

    /**
     * Define as coordenadas iniciais da entidade no plano da tela.
     *
     * @param coord_x_inicial coordenada X inicial em pixels
     * @param coord_y_inicial coordenada Y inicial em pixels
     */
    public void inicializar(int coord_x_inicial, int coord_y_inicial) {
        this.coord_x = coord_x_inicial;
        this.coord_y = coord_y_inicial;
    }

    /**
     * Retorna a forma elíptica que delimita a área de colisão da entidade.
     *
     * @return objeto {@link Shape} representando os limites da entidade
     */
    @Override
    public Shape getArea() {
        return new Ellipse2D.Double(this.coord_x, this.coord_y, this.largura, this.altura);
    }

    /**
     * Retorna a altura da entidade em pixels.
     *
     * @return altura em pixels
     */
    public int getAltura() {
        return this.altura;
    }

    /**
     * Retorna a largura da entidade em pixels.
     *
     * @return largura em pixels
     */
    public int getLargura() {
        return this.largura;
    }

    /**
     * Calcula e retorna a coordenada X do ponto central da entidade.
     *
     * @return coordenada X central em pixels
     */
    public int getCoordXCentro() {
        return this.coord_x + (this.largura / 2);
    }

    /**
     * Calcula e retorna a coordenada Y do ponto central da entidade.
     *
     * @return coordenada Y central em pixels
     */
    public int getCoordYCentro() {
        return this.coord_y + (this.altura / 2);
    }

    /**
     * Retorna a coordenada X do canto superior esquerdo da entidade.
     *
     * @return coordenada X em pixels
     */
    public int getCoordX() {
        return this.coord_x;
    }

    /**
     * Retorna a coordenada Y do canto superior esquerdo da entidade.
     *
     * @return coordenada Y em pixels
     */
    public int getCoordY() {
        return this.coord_y;
    }
}