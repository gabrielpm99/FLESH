package main.factories;

import interfaces.Factory;
import main.enums.MonstroEnum;
import main.monstros.*;

public class MonstroFactory implements Factory<Monstro, MonstroEnum> {
    @Override 
    public Monstro criar(MonstroEnum tipo_monstro) {
        return switch (tipo_monstro) {
            case BASICO -> new MonstroBasico(0, 0);
        };
    }
}
