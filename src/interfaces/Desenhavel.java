package interfaces;

import java.awt.Graphics2D;

/**
 * Interface que define o contrato para elementos visuais que podem ser renderizados na tela.
 */
public interface Desenhavel {
    /**
     * Renderiza o elemento utilizando o contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para desenhar o elemento
     */
    void desenhar(Graphics2D g2d);
}