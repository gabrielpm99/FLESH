package main.factories;

import interfaces.Factory;
import main.enums.JogadorEnum;
import main.jogadores.*;

/**
 * Fábrica responsável por instanciar as diferentes variantes de {@link Jogador}
 * a partir de {@link JogadorEnum}.
 */
public class JogadorFactory implements Factory<Jogador, JogadorEnum> {
    /**
     * Cria uma nova instância de jogador correspondente ao tipo especificado.
     *
     * @param tipo_jogador identificador da variante de jogador desejada
     * @return instância concreta de {@link Jogador}
     */
    @Override 
    public Jogador criar(JogadorEnum tipo_jogador) {
        return switch (tipo_jogador) {
            case BASICO -> new JogadorBasico();
        };
    }
}