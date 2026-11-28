package interfaces;

public interface Factory<Instancia, Tipo> {
    Instancia criar(Tipo tipo);
}
