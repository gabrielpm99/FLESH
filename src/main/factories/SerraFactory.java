package main.factories;

import interfaces.Factory;
import main.enums.SerraEnum;
import main.serras.*;

/**
 * Fábrica responsável por instanciar as diferentes variantes de {@link Serra}
 * a partir de {@link SerraEnum}.
 */
public class SerraFactory implements Factory<Serra, SerraEnum> {
    /**
     * Cria uma nova instância de serra correspondente ao tipo especificado.
     *
     * @param tipo_serra identificador da variante de serra desejada
     * @return instância concreta de {@link Serra}
     */
    @Override
    public Serra criar(SerraEnum tipo_serra) {
        return switch (tipo_serra) {
            case PRIMEIRA -> new SerraPrimeira();
            case SEGUNDA -> new SerraSegunda();
            case TERCEIRA -> new SerraTerceira();
            case QUARTA -> new SerraQuarta();
        };
    }
}