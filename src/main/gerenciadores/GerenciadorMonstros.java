package main.gerenciadores;

import java.util.List;

import config.Configuracoes;
import main.enums.MonstroEnum;
import main.geradores.Gerador;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.monstros.Monstro;
import main.regras.Consumo;
import main.regras.Fome;
import main.serras.Serra;

/**
 * Gerenciador especializado nos monstros do jogo, coordenando fuga de ameaças,
 * movimentação, consumo pelo jogador e reaparecimento (respawn).
 */
public class GerenciadorMonstros extends Gerenciador<Monstro, MonstroEnum> {
    private final Consumo consumo;
    private final Fome fome;
    private final List<Serra> lista_serras;

    /**
     * Constrói o gerenciador de monstros e gera a população inicial no mapa.
     *
     * @param gerador gerador responsável pela criação e posicionamento dos monstros
     * @param jogador instância do jogador que persegue e consome os monstros
     * @param mapa mapa onde os monstros se deslocam
     * @param consumo controlador de contagem de monstros consumidos
     * @param fome controlador de fome saciada ao consumir um monstro
     * @param lista_serras lista de serras ativas que representam ameaça aos monstros
     * @throws IllegalArgumentException se {@code consumo}, {@code fome} ou {@code lista_serras} forem nulos
     */
    public GerenciadorMonstros(Gerador<Monstro, MonstroEnum> gerador, Jogador jogador, Mapa mapa, Consumo consumo, Fome fome, List<Serra> lista_serras) {
        super(gerador, jogador, mapa);

        if(consumo == null) {
            throw new IllegalArgumentException("A instância de consumo não pode ser nula");
        }
        if(fome == null) {
            throw new IllegalArgumentException("A instância de fome não pode ser nula");
        }
        if(lista_serras == null) {
            throw new IllegalArgumentException("A lista de serras não pode ser nula");
        }

        this.consumo = consumo;
        this.fome = fome;
        this.lista_serras = lista_serras;

        this.lista_entidades.addAll(this.gerador.gerar());
    }

    /**
     * Executa a atualização dos monstros ativos e processa o temporizador
     * de reaparecimento dos monstros abatidos.
     */
    @Override
    public void gerenciar() {
        this.atualizar();
        this.respawnar();
    }

    /**
     * Calcula a fuga em relação ao jogador e às serras, aplica o sentido consolidado,
     * movimenta cada monstro vivo e verifica o consumo pelo jogador.
     */
    @Override
    protected void atualizar() {
        for(Monstro monstro : this.lista_entidades) {
            if(!monstro.getEstaVivo()) {
                continue;
            }

            monstro.calcularDirecaoFuga(this.jogador);
            for(Serra serra : this.lista_serras) {
                monstro.calcularDirecaoFuga(serra);
            }

            monstro.fugir();
            monstro.movimentar(this.mapa);
            if(monstro.checarColisaoCirculos(monstro, this.jogador)) {
                this.consumo.consumir();
                this.fome.saciarFome();

                monstro.morrer();
            }
        }
    }

    /**
     * Incrementa o tempo de espera dos monstros mortos e os reposiciona no mapa
     * ao atingir o tempo necessário de reaparecimento.
     */
    private void respawnar() {
        for(Monstro monstro : this.lista_entidades) {
            if(monstro.getEstaVivo()) {
                continue;
            }

            long tempo_respawn_nanos = monstro.getTempoRespawnMs() * Configuracoes.NANOS_POR_MS;

            monstro.addTempoRespawnDecorridoNanos((long) Configuracoes.NANOS_POR_TICK);

            if(monstro.getTempoRespawnDecorridoNanos() >= tempo_respawn_nanos) {
                this.gerador.posicionar(monstro);
            }
        }
    }
}