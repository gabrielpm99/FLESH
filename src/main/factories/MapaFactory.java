package main.factories;

import interfaces.Factory;
import main.enums.MapaEnum;
import main.mapas.*;

public class MapaFactory implements Factory<Mapa, MapaEnum> {
    @Override 
    public Mapa criar(MapaEnum tipo_mapa) {
        return switch (tipo_mapa) {
            case BASICO -> new MapaBasico();
        };
    }
}
