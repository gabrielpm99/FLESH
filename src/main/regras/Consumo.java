package main.regras;

/**
 * Gerencia a contagem de monstros consumidos pelo jogador e calcula o estágio
 * de progressão correspondente.
 */
public class Consumo {
    private static final int ESTAGIO_1 = 15;
    private static final int ESTAGIO_2 = 30;
    private static final int ESTAGIO_3 = 45;


    private int monstros_consumidos;

    /**
     * Constrói um controlador de consumo inicializado com zero monstros consumidos.
     */
    public Consumo() {
        this.monstros_consumidos = 0;
    }


    /**
     * Incrementa em uma unidade o total de monstros consumidos pelo jogador.
     */
    public void consumir() {
        this.monstros_consumidos += 1;
    }

    /**
     * Reinicia a contagem de monstros consumidos para zero.
     */
    public void resetar() {
        this.monstros_consumidos = 0;
    }

    /**
     * Calcula o estágio atual de evolução com base na quantidade acumulada de monstros consumidos.
     *
     * @return nível do estágio atual entre {@code 0} e {@code 3}
     */
    public int getEstagio() {
        if(this.monstros_consumidos < ESTAGIO_1) {
            return 0;
        } else if (this.monstros_consumidos < ESTAGIO_2) {
            return 1;
        } else if (this.monstros_consumidos < ESTAGIO_3) {
            return 2;
        } else {
            return 3;
        }
    }

    /**
     * Retorna o número total de monstros consumidos na partida atual.
     *
     * @return quantidade de monstros consumidos
     */
    public int getMonstrosConsumidos() {
        return this.monstros_consumidos;
    }
}