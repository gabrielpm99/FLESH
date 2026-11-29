package main.factories;

import interfaces.Factory;
import main.enums.MonstroEnum;
import main.monstros.*;

/**
 * Fábrica responsável por instanciar as diferentes variantes de {@link Monstro}
 * a partir de {@link MonstroEnum}.
 */
public class MonstroFactory implements Factory<Monstro, MonstroEnum> {
    /**
     * Cria uma nova instância de monstro correspondente ao tipo especificado.
     *
     * @param tipo_monstro identificador da variante de monstro desejada
     * @return instância concreta de {@link Monstro}
     */
    @Override 
    public Monstro criar(MonstroEnum tipo_monstro) {
        return switch (tipo_monstro) {
            case BASICO -> new MonstroBasico(0, 0);
        };
    }
}