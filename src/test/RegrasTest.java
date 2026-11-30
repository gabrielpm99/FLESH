package test;

import config.Configuracoes;
import main.gerenciadores.GerenciadorFome;
import main.jogadores.Jogador;
import main.jogadores.JogadorBasico;
import main.mapas.Mapa;
import main.mapas.MapaBasico;
import main.regras.Consumo;
import main.regras.Fome;
import main.regras.TempoSobrevivencia;

/**
 * Suíte de testes responsável por validar as regras de {@link Fome}, {@link Consumo},
 * {@link TempoSobrevivencia} e a morte por inanição via {@link GerenciadorFome}.
 */
public final class RegrasTest {
    /**
     * Construtor privado para impedir a instanciação da classe de testes.
     */
    private RegrasTest() {}

    /**
     * Executa todos os testes relacionados às regras da partida.
     */
    public static void executar() {
        testarFome();
        testarConsumo();
        testarTempoSobrevivencia();
        testarMortePorFome();
    }

    /**
     * Testa o acúmulo, saciedade e reinício do contador de fome.
     */
    private static void testarFome() {
        Fome fome = new Fome();
        assert fome.getTempoFomeDecorridoNanos() == 0 : "Fome deve iniciar zerada";

        fome.addTempoFomeDecorridoNanos(2 * Configuracoes.NANOS_POR_SEGUNDO);
        assert fome.getTempoFomeDecorridoNanos() == 2 * Configuracoes.NANOS_POR_SEGUNDO : "Fome deve acumular nanossegundos";

        fome.saciarFome();
        assert fome.getTempoFomeDecorridoNanos() == 0 : "Saciar fome deve zerar o contador";

        fome.addTempoFomeDecorridoNanos(Configuracoes.NANOS_POR_SEGUNDO);
        fome.resetar();
        assert fome.getTempoFomeDecorridoNanos() == 0 : "Resetar fome deve zerar o contador";
    }

    /**
     * Testa a contagem de monstros consumidos, a transição de estágios e o reinício.
     */
    private static void testarConsumo() {
        Consumo consumo = new Consumo();
        assert consumo.getMonstrosConsumidos() == 0 : "Consumo deve iniciar em 0";
        assert consumo.getEstagio() == 0 : "Estágio inicial deve ser 0";

        for(int i = 0; i < 15; i++) {
            consumo.consumir();
        }
        assert consumo.getMonstrosConsumidos() == 15 : "Deve contabilizar 15 monstros";
        assert consumo.getEstagio() == 1 : "Aos 15 monstros o estágio deve ser 1";

        for(int i = 0; i < 15; i++) {
            consumo.consumir();
        }
        assert consumo.getEstagio() == 2 : "Aos 30 monstros o estágio deve ser 2";

        for(int i = 0; i < 15; i++) {
            consumo.consumir();
        }
        assert consumo.getEstagio() == 3 : "Aos 45 monstros o estágio deve ser 3";

        consumo.resetar();
        assert consumo.getMonstrosConsumidos() == 0 && consumo.getEstagio() == 0 : "Resetar consumo deve voltar ao estágio 0";
    }

    /**
     * Testa a conversão de nanossegundos para segundos e a rejeição de valores negativos.
     */
    private static void testarTempoSobrevivencia() {
        TempoSobrevivencia tempo = new TempoSobrevivencia();
        tempo.addTempoVivoNanos(2_500_000_000L);
        assert Math.abs(tempo.getTempoVivoSegundos() - 2.5) < 0.0001 : "Tempo vivo deve converter para 2.5 segundos";

        tempo.resetar();
        assert tempo.getTempoVivoSegundos() == 0.0 : "Resetar tempo deve zerar segundos";

        try {
            tempo.addTempoVivoNanos(-1);
            assert false : "Tempo negativo deve lançar exceção";
        } catch (IllegalArgumentException e) {
            // Exceção esperada
        }
    }

    /**
     * Testa a integração entre {@link Fome}, {@link GerenciadorFome} e {@link Jogador}
     * até atingir o tempo limite sem alimentação.
     */
    private static void testarMortePorFome() {
        Mapa mapa = new MapaBasico();
        mapa.inicializar(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);

        Jogador jogador = new JogadorBasico();
        jogador.inicializar(mapa);

        Fome fome = new Fome();
        GerenciadorFome gerenciador_fome = new GerenciadorFome(fome, jogador);

        long tempo_morte_nanos = Fome.TEMPO_MORTE_FOME_MS * Configuracoes.NANOS_POR_MS;
        long nanos_por_tick = (long) Configuracoes.NANOS_POR_TICK;
        int ticks_ate_morrer = (int) Math.ceil((double) tempo_morte_nanos / nanos_por_tick);

        for(int i = 0; i < ticks_ate_morrer; i++) {
            gerenciador_fome.gerenciar();
        }
        assert !jogador.getEstaVivo() : "Jogador deve morrer ao atingir o tempo limite de fome";
    }
}