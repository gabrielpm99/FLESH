package main.gerenciadores;

import java.util.List;
import java.util.function.IntSupplier;

import config.Configuracoes;
import main.enums.SerraEnum;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.serras.Serra;

/**
 * Gerenciador especializado nas serras obstáculo do jogo, responsável por movimentá-las
 * e verificar colisões fatais com o jogador.
 */
public class GerenciadorSerras extends Gerenciador<Serra, SerraEnum> {
    /** Fornecedor do estágio de consumo usado para decidir quantas serras ativar. */
    private final IntSupplier getEstagio;

    /** Estágio de consumo consultado na atualização mais recente. */
    private int estagio;

    /**
     * Constrói o gerenciador de serras e gera as instâncias iniciais no mapa.
     *
     * @param gerador gerador responsável por criar e posicionar as serras
     * @param jogador instância do jogador sujeito à colisão
     * @param mapa mapa onde as serras se deslocam
     * @param getEstagio fornecedor do estágio atual de consumo
     */
    public GerenciadorSerras(Gerador<Serra, SerraEnum> gerador, Jogador jogador, Mapa mapa, IntSupplier getEstagio) {
        super(gerador, jogador, mapa);

        this.lista_entidades.addAll(this.gerador.gerar());

        this.getEstagio = getEstagio;
        this.atualizarEstagio();
    }

    /**
     * Executa o ciclo de atualização das serras a cada tick do jogo.
     */
    @Override
    public void gerenciar() {
        atualizar();
    }

    /**
     * Atualiza o estágio de consumo, ativa as serras correspondentes, respeita
     * o atraso inicial de movimento e verifica colisões com o jogador.
     */
    @Override
    protected void atualizar() {
        this.atualizarEstagio();

        for(int i = 0; i <= this.estagio; i++) {
            Serra serra = this.lista_entidades.get(i);

            serra.ativar();

            if(serra.checarDelaySerra()) {
                serra.addTempoDecorridoDelaySerra();
                continue;
            }

            serra.movimentar(mapa);

            if(serra.checarColisaoCirculos(serra, this.jogador)) {
                this.matarJogador();
            }
        }
    }

    /**
     * Consulta o fornecedor e armazena o estágio atual de consumo.
     */
    private void atualizarEstagio() {
        this.estagio = getEstagio.getAsInt();
    }

    /**
     * Marca o jogador como morto após colisão com uma serra.
     */
    private void matarJogador() {
        this.jogador.morrer();
    }

    /**
     * Retorna a lista de serras gerenciadas no mapa.
     *
     * @return lista de instâncias de {@link Serra}
     */
    public List<Serra> getListaEntidades() {
        return this.lista_entidades;
    }
}