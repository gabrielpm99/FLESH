package main.factories;

import interfaces.Factory;
import main.enums.JogadorEnum;
import main.jogadores.*;

public class JogadorFactory implements Factory<Jogador, JogadorEnum> {
    @Override 
    public Jogador criar(JogadorEnum tipo_jogador) {
        return switch (tipo_jogador) {
            case BASICO -> new JogadorBasico();
        };
    }
}
