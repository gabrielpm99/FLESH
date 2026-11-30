package main.mapas;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;

import interfaces.Colidivel;
import interfaces.Desenhavel;
import main.entidades.Entidade;

/**
 * Classe abstrata que representa a arena jogável, definindo sua geometria,
 * centralização na janela, detecção de saída de borda e renderização.
 */
public abstract class Mapa implements Colidivel, Desenhavel {
    private final int largura;
    private final int altura;

    private int coord_x;
    private int coord_y;

    /**
     * Constrói um mapa com as dimensões especificadas.
     *
     * @param largura largura da área jogável em pixels
     * @param altura altura da área jogável em pixels
     * @throws IllegalArgumentException se {@code largura} ou {@code altura} forem menores ou iguais a zero
     */
    public Mapa(int largura, int altura) {
        if(largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("A largura e altura do mapa devem ser valores positivos");
        }

        this.largura = largura;
        this.altura = altura;
    }

    /**
     * Calcula as coordenadas superiores esquerdas do mapa para centralizá-lo na janela.
     *
     * @param largura_janela largura total da janela em pixels
     * @param altura_janela altura total da janela em pixels
     */
    public void inicializar(int largura_janela, int altura_janela) {
        this.coord_x = (largura_janela - this.largura) / 2;
        this.coord_y = (altura_janela - this.altura) / 2;
    }

    /**
     * Verifica se a entidade está fora dos limites retangulares do mapa.
     *
     * @param entidade entidade cuja posição e dimensões serão verificadas
     * @return {@code true} se a entidade ultrapassar os limites; caso contrário, {@code false}
     * @throws IllegalArgumentException se {@code entidade} for nula
     */
    @Override
    public boolean checarColisaoRetangulo(Entidade entidade) {
        if(entidade == null) {
            throw new IllegalArgumentException("A entidade colidível não pode ser nula");
        }

        return !((this.getArea()).contains(entidade.getCoordX(), entidade.getCoordY(), entidade.getLargura(), entidade.getAltura()));
    }


    /**
     * Retorna a forma geométrica que delimita a área jogável do mapa.
     *
     * @return área do mapa como {@link Shape}
     */
    @Override
    public Shape getArea() {
        return new Rectangle2D.Double(this.coord_x, this.coord_y, this.largura, this.altura);
    }

    /**
     * Retorna a coordenada X do canto superior esquerdo do mapa.
     *
     * @return coordenada X em pixels
     */
    public int getCoordX() {
        return this.coord_x;
    }

    /**
     * Retorna a coordenada Y do canto superior esquerdo do mapa.
     *
     * @return coordenada Y em pixels
     */
    public int getCoordY() {
        return this.coord_y;
    }

    /**
     * Retorna a largura total do mapa em pixels.
     *
     * @return largura em pixels
     */
    public int getLargura() {
        return this.largura;
    }

    /**
     * Retorna a altura total do mapa em pixels.
     *
     * @return altura em pixels
     */
    public int getAltura() {
        return this.altura;
    }


    /**
     * Desenha o contorno da área jogável no contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.draw(this.getArea());
    }
}