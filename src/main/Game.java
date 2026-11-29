package main;

import gui.PainelJogo;
import input.InputTeclado;
import interfaces.Desenhavel;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import config.Configuracoes;
import main.enums.JogadorEnum;
import main.enums.MapaEnum;
import main.factories.JogadorFactory;
import main.factories.MapaFactory;
import main.geradores.GeradorMonstros;
import main.geradores.GeradorSerras;
import main.gerenciadores.GerenciadorFome;
import main.gerenciadores.GerenciadorMonstros;
import main.gerenciadores.GerenciadorSerras;
import main.gerenciadores.GerenciadorTempoSobrevivencia;
import main.jogadores.Jogador;
import main.mapas.Mapa;
import main.regras.Consumo;
import main.regras.Fome;
import main.regras.TempoSobrevivencia;

public class Game {
    private final GameLoop game_loop;

    private PainelJogo painel;
    
    private final MapaFactory mapa_factory;
    private final JogadorFactory jogador_factory;
    private final GeradorSerras gerador_serras;
    private final GeradorMonstros gerador_monstros;
    private final GerenciadorSerras gerenciador_serras;
    private final GerenciadorMonstros gerenciador_monstros;
    private final GerenciadorFome gerenciador_fome;
    private final GerenciadorTempoSobrevivencia gerenciador_tempo_sobrevivencia;

    private final Mapa mapa;
    private final Jogador jogador;
    private final Consumo consumo;
    private final Fome fome;
    private final TempoSobrevivencia tempo_sobrevivencia;
    private final InputTeclado input_teclado;

    private final List<Desenhavel> lista_elementos_desenhaveis;
    private final Object trava_estado;

    private volatile boolean pausado;

    public Game() {
        this.trava_estado = new Object();
        this.pausado = false;

        this.mapa_factory = new MapaFactory();
        this.jogador_factory = new JogadorFactory();

        this.mapa = this.mapa_factory.criar(MapaEnum.BASICO);
        this.mapa.inicializar(Configuracoes.LARGURA_JANELA, Configuracoes.ALTURA_JANELA);

        this.jogador = this.jogador_factory.criar(JogadorEnum.BASICO);
        this.jogador.inicializar(this.mapa);

        this.consumo = new Consumo();
        this.fome = new Fome();
        this.tempo_sobrevivencia = new TempoSobrevivencia();

        this.input_teclado = new InputTeclado(
            this.jogador,
            this::alternarPausa,
            this::resetar
        );

        this.lista_elementos_desenhaveis = new ArrayList<>();
        adicionarDesenhaveis(this.mapa, this.jogador);

        this.gerador_monstros = new GeradorMonstros(this.mapa, this.jogador);
        this.gerador_serras = new GeradorSerras(this.mapa, this.jogador);

        this.gerenciador_serras = new GerenciadorSerras(this.gerador_serras, this.jogador, this.mapa);
        this.gerenciador_monstros = new GerenciadorMonstros(this.gerador_monstros, this.jogador, this.mapa, this.consumo, this.fome);
        this.gerenciador_fome = new GerenciadorFome(this.fome, this.jogador);
        this.gerenciador_tempo_sobrevivencia = new GerenciadorTempoSobrevivencia(this.tempo_sobrevivencia, this.jogador);

        adicionarDesenhaveis(this.gerenciador_monstros.getListaEntidades());
        adicionarDesenhaveis(this.gerenciador_serras.getListaEntidades());


        this.game_loop = new GameLoop(this::atualizarEstadosJogo, this::atualizarPainel);
    }

    private void atualizarEstadosJogo() {
        synchronized(this.trava_estado) {
            if(this.pausado || !this.jogador.getEstaVivo()) {
                return;
            }

            this.jogador.movimentar(this.mapa);

            if(!(this.jogador.getMovimentouPrimeiraVez())) {
                return;
            }

            this.gerenciador_monstros.gerenciar();
            this.gerenciador_serras.gerenciar();
            this.gerenciador_fome.gerenciar();
            this.gerenciador_tempo_sobrevivencia.gerenciar();
        }
    }

    private void atualizarPainel() {
        if(painel == null) {
            return;
        }

        painel.repaint();
    }

    private void adicionarDesenhaveis(Desenhavel... elementos) {
        if(elementos == null) {
            throw new IllegalArgumentException("Os elementos desenháveis não podem ser nulos");
        }

        for(Desenhavel elemento : elementos) {
            synchronized (this.lista_elementos_desenhaveis) {
                this.lista_elementos_desenhaveis.add(elemento);
            }
        }
    }

    private void adicionarDesenhaveis(List<? extends Desenhavel> elementos) {
        if(elementos == null) {
            throw new IllegalArgumentException("A lista elementos desenháveis não pode ser nula");
        }

        synchronized(this.lista_elementos_desenhaveis) {
            this.lista_elementos_desenhaveis.addAll(elementos);
        }
    }
    
    public void desenharElementos(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d (gui) não pode ser nula");
        }

        synchronized(this.trava_estado) {
            synchronized (this.lista_elementos_desenhaveis) {
                for(Desenhavel elemento : this.lista_elementos_desenhaveis) {
                    elemento.desenhar(g2d);
                }
            }
        }
    }

    public void iniciar() {
        this.game_loop.iniciar();
    }

    public void parar() {
        this.game_loop.parar();
    }

    public void alternarPausa() {
        synchronized(this.trava_estado) {
            if(!this.jogador.getEstaVivo()) {
                return;
            }

            this.pausado = !this.pausado;
            if(this.pausado) {
                this.jogador.limparMovimento();
            }
        }
    }

    public void resetar() {
        synchronized(this.trava_estado) {
            this.pausado = false;
            this.jogador.inicializar(this.mapa);
            this.consumo.resetar();
            this.fome.resetar();
            this.gerenciador_monstros.resetar();
            this.gerenciador_serras.resetar();
            this.gerenciador_tempo_sobrevivencia.resetar();
        }
    }

    public boolean getPausado() {
        return this.pausado;
    }

    public Mapa getMapa() {
        return this.mapa;
    }

    public Jogador getJogador() {
        return this.jogador;
    }

    public InputTeclado getInputTeclado() {
        return this.input_teclado;
    }

    public double getTempoVivo() {
        synchronized(this.trava_estado) {
            return (double) this.tempo_sobrevivencia.getTempoVivoSegundos();
        }
    }
    
    public Consumo getConsumo() {
        return this.consumo;
    }

    public Fome getFome() {
        return this.fome;
    }

    public void setPainel(PainelJogo painel) {
        if(painel == null) {
            throw new IllegalArgumentException("A instância de painel não pode ser nula");
        }

        this.painel = painel;
    }
}