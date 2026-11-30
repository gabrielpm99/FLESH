package main.monstros;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

import main.entidades.Entidade;
import main.mapas.Mapa;

/**
 * Classe abstrata que representa as criaturas consumíveis do jogo,
 * definindo comportamento de perambulação aleatória, fuga do jogador, morte e respawn.
 */
public abstract class Monstro extends Entidade {
    /** Quantidade inicial de monstros gerados na partida. */
    public static final int QUANTIDADE_MONSTROS = 5;
    private static final int AJUSTE_REGIAO_NASCIMENTO = 1;

    private final Random randomico;

    private final int distancia_fuga;

    private boolean esta_vivo;

    private long tempo_respawn_decorrido_nanos;

    private int soma_direcao_eixo_x = 0;
    private int soma_direcao_eixo_y = 0;
    private boolean existe_entidade_proxima = false;

    private int direcao_eixo_x;
    private int direcao_eixo_y;

    private boolean esta_fugindo;

    private int chance_troca_direcao;
    
    /**
     * Constrói um monstro com atributos físicos e parâmetros comportamentais de fuga e direção.
     *
     * @param largura largura do monstro em pixels
     * @param altura altura do monstro em pixels
     * @param velocidade velocidade de deslocamento em pixels por tick
     * @param distancia_fuga distância máxima em pixels na qual o monstro passa a fugir do jogador
     * @param chance_troca_direcao fator inverso de probabilidade para sorteio de nova direção
     * @throws IllegalArgumentException se {@code distancia_fuga} for menor ou igual a zero
     */
    public Monstro(int largura, int altura, int velocidade, int distancia_fuga, int chance_troca_direcao) {
        super(largura, altura, velocidade);
        
        if(distancia_fuga <= 0) {
            throw new IllegalArgumentException("A distância de fuga não pode ser menor ou igual a 0");
        }
        

        this.distancia_fuga = distancia_fuga;

        this.tempo_respawn_decorrido_nanos = 0;

        this.esta_vivo = true;

        this.randomico = new Random();

        this.esta_fugindo = false;

        this.chance_troca_direcao = chance_troca_direcao;

        sortearDirecao();
    }


    /**
     * Movimenta o monstro pelo mapa, sorteando novas direções aleatoriamente quando não está
     * em fuga e revertendo deslocamentos que ultrapassem as bordas da área jogável.
     *
     * @param mapa mapa que delimita o espaço de movimentação do monstro
     * @throws IllegalArgumentException se {@code mapa} for nulo
     */
    @Override
    public void movimentar(Mapa mapa) {
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        
        if((!this.esta_fugindo) && (this.randomico.nextInt(chance_troca_direcao) == 0)) {
            sortearDirecao();
        }


        this.coord_x += this.direcao_eixo_x * this.velocidade;
        if(mapa.checarColisaoRetangulo(this)) {
            this.coord_x -= this.direcao_eixo_x * this.velocidade;
            
            if(!this.esta_fugindo) {
                sortearDirecao();
            }
        }

        this.coord_y += this.direcao_eixo_y * this.velocidade;
        if(mapa.checarColisaoRetangulo(this)) {
            this.coord_y -= this.direcao_eixo_y * this.velocidade;
            
            if(!this.esta_fugindo) {
                sortearDirecao();
            }
        }
    }

    /**
     * Posiciona o monstro em coordenadas aleatórias dentro dos limites do mapa
     * e reinicia seus estados de vida, fuga e temporizador de respawn.
     *
     * @param coord_x_mapa coordenada X inicial da área útil do mapa
     * @param coord_y_mapa coordenada Y inicial da área útil do mapa
     * @param largura_mapa largura total da área útil do mapa em pixels
     * @param altura_mapa altura total da área útil do mapa em pixels
     */
    public void inicializar(int coord_x_mapa, int coord_y_mapa, int largura_mapa, int altura_mapa) {
        this.coord_x = ((coord_x_mapa + AJUSTE_REGIAO_NASCIMENTO) + (this.randomico.nextInt(largura_mapa - this.largura) - AJUSTE_REGIAO_NASCIMENTO));
        this.coord_y = ((coord_y_mapa + AJUSTE_REGIAO_NASCIMENTO) + (this.randomico.nextInt(altura_mapa - this.altura) - AJUSTE_REGIAO_NASCIMENTO));

        this.esta_vivo = true;
        this.esta_fugindo = false;
        sortearDirecao();
        this.resetTempoRespawnDecorridoNanos();
    }

    /**
     * Sorteia uma nova direção não nula nos eixos X e Y entre os valores -1, 0 e 1.
     */
    private void sortearDirecao() {
        this.direcao_eixo_x = this.randomico.nextInt(3) - 1;
        this.direcao_eixo_y = this.randomico.nextInt(3) - 1;

        if(direcao_eixo_x == 0 && direcao_eixo_y == 0) {
            direcao_eixo_x = 1;
        }
    }


    /**
     * Consolida as direções acumuladas por {@link #calcularDirecaoFuga(Entidade)} no tick atual,
     * define o estado e o sentido de fuga evitando que o monstro fique parado e limpa os acumuladores.
     */
    public void fugir() {
        this.esta_fugindo = existe_entidade_proxima;

        if(this.esta_fugindo) {
            int nova_direcao_eixo_x = Integer.signum(soma_direcao_eixo_x);
            int nova_direcao_eixo_y = Integer.signum(soma_direcao_eixo_y);

            if(nova_direcao_eixo_x == 0 && nova_direcao_eixo_y == 0) {
                sortearDirecao();
            } else {
                this.direcao_eixo_x = nova_direcao_eixo_x;
                this.direcao_eixo_y = nova_direcao_eixo_y;
            }
        }

        this.soma_direcao_eixo_x = 0;
        this.soma_direcao_eixo_y = 0;
        this.existe_entidade_proxima = false;
    }


    /**
     * Avalia a distância real entre as bordas do monstro e de uma entidade ameaçadora,
     * acumulando o sentido oposto nos eixos X e Y caso esteja dentro da distância de fuga.
     *
     * @param entidade entidade ameaçadora a ser avaliada para fuga
     * @throws IllegalArgumentException se {@code entidade} for nula
     */
    public void calcularDirecaoFuga(Entidade entidade) {
        if(entidade == null) {
            throw new IllegalArgumentException("A lista de entidades não pode ser nula");
        }

        int soma_raios_eixo_x = (this.largura / 2) + (entidade.getLargura() / 2);
        int soma_raios_eixo_y = (this.altura / 2) + (entidade.getAltura() / 2);

        int distancia_eixo_x = Math.abs(this.getCoordXCentro() - entidade.getCoordXCentro()) - soma_raios_eixo_x;
        int distancia_eixo_y = Math.abs(this.getCoordYCentro() - entidade.getCoordYCentro()) - soma_raios_eixo_y;

        if((distancia_eixo_x <= this.distancia_fuga) && (distancia_eixo_y <= this.distancia_fuga)) {
            existe_entidade_proxima = true;

            if(this.getCoordXCentro() < entidade.getCoordXCentro()) {
                soma_direcao_eixo_x -= 1;
            } 
            else if(this.getCoordXCentro() > entidade.getCoordXCentro()) {
                soma_direcao_eixo_x += 1;
            }
            

            if(this.getCoordYCentro() < entidade.getCoordYCentro()) {
                soma_direcao_eixo_y -= 1;
            } 
            else if(this.getCoordYCentro() > entidade.getCoordYCentro()) {
                soma_direcao_eixo_y += 1;
            }
        }
    }


    /**
     * Incrementa o tempo decorrido desde a morte do monstro para controle de reaparecimento.
     *
     * @param nanos_decorridos tempo em nanossegundos a ser somado ao contador de respawn
     */
    public void addTempoRespawnDecorridoNanos(long nanos_decorridos) {
        this.tempo_respawn_decorrido_nanos += nanos_decorridos;
    }

    /**
     * Retorna o tempo acumulado desde que o monstro foi consumido.
     *
     * @return tempo decorrido para respawn em nanossegundos
     */
    public long getTempoRespawnDecorridoNanos() {
        return this.tempo_respawn_decorrido_nanos;
    }

    /**
     * Zera o contador de tempo decorrido para respawn do monstro.
     */
    public void resetTempoRespawnDecorridoNanos() {
        this.tempo_respawn_decorrido_nanos = 0;
    }

    /**
     * Retorna o tempo total necessário para que este tipo de monstro reapareça após morrer.
     *
     * @return tempo de respawn em nanossegundos
     */
    public abstract long getTempoRespawnNanos();

    /**
     * Indica se o monstro está vivo e ativo no mapa.
     *
     * @return {@code true} se o monstro estiver vivo; {@code false} se estiver aguardando respawn
     */
    public boolean getEstaVivo() {
        return this.esta_vivo;
    }

    /**
     * Marca o monstro como morto após ser consumido pelo jogador.
     */
    public void morrer() {
        this.esta_vivo = false;
    }


    /**
     * Desenha o monstro na tela caso ele esteja vivo.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }
        
        if(!this.esta_vivo){
            return;
        }
        
        g2d.setColor(Color.RED);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}