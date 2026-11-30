package test;

/**
 * Classe orquestradora responsável por executar todas as suítes de teste do projeto.
 */
public class MainTest {
    /**
     * Construtor privado para impedir a instanciação da classe principal de testes.
     */
    private MainTest() {}

    /**
     * Ponto de entrada da bateria de testes. Exige que a JVM esteja executando com {@code -ea}.
     *
     * @param args argumentos de linha de comando
     */
    public static void main(String[] args) {
        verificarAssertionsAtivas();

        RegrasTest.executar();
        ColisoesTest.executar();
        JogadorTest.executar();
        ParametrosNulosTest.executar();

        System.out.println("Todos os testes passaram com sucesso.");
    }

    /**
     * Garante que a JVM foi iniciada com {@code -ea} para que os {@code assert} sejam avaliados.
     *
     * @throws IllegalStateException se as assertions estiverem desativadas
     */
    private static void verificarAssertionsAtivas() {
        boolean asserts_ativos = false;
        assert (asserts_ativos = true);
        if(!asserts_ativos) {
            throw new IllegalStateException("Execute os testes com assertions ativadas: java -ea -cp bin test.MainTest");
        }
    }
}