package interfaces;

import java.awt.Rectangle;
import java.awt.Shape;

import main.entidades.Entidade;

/**
 * Interface que define o contrato e os métodos padrão para verificação de colisão
 * entre elementos geométricos e entidades do jogo.
 */
public interface Colidivel {
    /**
     * Retorna a forma geométrica que representa a área de colisão do objeto.
     *
     * @return objeto {@link Shape} correspondente aos limites do elemento
     */
    Shape getArea();
    
    /**
     * Verifica se a área deste objeto intersecta a área retangular da entidade informada.
     *
     * @param entidade entidade cuja área será verificada quanto à interseção
     * @return {@code true} se houver colisão entre as áreas; {@code false} caso contrário
     * @throws IllegalArgumentException se a entidade informada for nula
     */
    default boolean checarColisaoRetangulo(Entidade entidade) {
        if(entidade == null) {
            throw new IllegalArgumentException("A entidade colidível não pode ser nula");
        }

        return (this.getArea()).intersects((Rectangle) entidade.getArea());
    }

    /**
     * Verifica se há colisão circular entre duas entidades com base na distância
     * entre seus centros e na soma de seus raios.
     *
     * @param entidade_1 primeira entidade participante da verificação
     * @param entidade_2 segunda entidade participante da verificação
     * @return {@code true} se os círculos se tocarem ou se sobrepuserem; {@code false} caso contrário
     */
    default boolean checarColisaoCirculos(Entidade entidade_1, Entidade entidade_2) {
        double raio_elipse_1 = entidade_1.getLargura() / 2;
        double raio_elipse_2 = entidade_2.getLargura() / 2;
        
        double distancia_elipses_x = entidade_1.getCoordXCentro() - entidade_2.getCoordXCentro();
        double distancia_elipses_y = entidade_1.getCoordYCentro() - entidade_2.getCoordYCentro();

        double distancia_elipses_ao_quadrado = (distancia_elipses_x * distancia_elipses_x) + (distancia_elipses_y * distancia_elipses_y);

        double soma_raios_elipses_ao_quadrado = (raio_elipse_1 + raio_elipse_2) * (raio_elipse_1 + raio_elipse_2);

        return distancia_elipses_ao_quadrado <= soma_raios_elipses_ao_quadrado;
    }
}