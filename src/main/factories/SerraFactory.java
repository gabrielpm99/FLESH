package main.factories;

import interfaces.Factory;
import main.enums.SerraEnum;
import main.serras.*;

public class SerraFactory implements Factory<Serra, SerraEnum> {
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
