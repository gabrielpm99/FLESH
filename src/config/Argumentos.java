package config;

/**
 * Classe utilitária final que armazena e fornece acesso seguro aos argumentos
 * recebidos pela linha de comando na inicialização da aplicação.
 */
public final class Argumentos {
    private static String[] valor = new String[0];

    private Argumentos() {} // pra evitar new Argumentos()

    /**
     * Retorna uma cópia do vetor de argumentos definidos na inicialização.
     *
     * @return cópia do array de argumentos da linha de comando
     */
    public static String[] obter() { return valor.clone(); }

    /**
     * Armazena uma cópia dos argumentos recebidos pela aplicação.
     *
     * @param args vetor de argumentos passados na execução do programa
     */
    public static void definir(String[] args) { valor = args.clone(); }
}