package interfaces;

/**
 * Interface genérica que define o contrato para fábricas de objetos do jogo.
 *
 * @param <Instancia> tipo do objeto concreto que será criado
 * @param <Tipo> tipo do identificador ou enumeração utilizado para selecionar a variante a ser criada
 */
public interface Factory<Instancia, Tipo> {
    /**
     * Cria e retorna uma nova instância correspondente ao tipo especificado.
     *
     * @param tipo identificador da variante do objeto a ser instanciado
     * @return nova instância criada do tipo {@code Instancia}
     */
    Instancia criar(Tipo tipo);
}