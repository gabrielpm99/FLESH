package main.factories;

import interfaces.Factory;
import main.enums.MapaEnum;
import main.mapas.*;

/**
 * Fábrica responsável por instanciar as diferentes variantes de {@link Mapa}
 * a partir de {@link MapaEnum}.
 */
public class MapaFactory implements Factory<Mapa, MapaEnum> {
    /**
     * Cria uma nova instância de mapa correspondente ao tipo especificado.
     *
     * @param tipo_mapa identificador da variante de mapa desejada
     * @return instância concreta de {@link Mapa}
     */
    @Override 
    public Mapa criar(MapaEnum tipo_mapa) {
        return switch (tipo_mapa) {
            case BASICO -> new MapaBasico();
        };
    }
}