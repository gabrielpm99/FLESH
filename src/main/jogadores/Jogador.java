package main.jogadores;

import main.entidades.Entidade;
import main.mapas.Mapa;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Classe abstrata que representa o personagem controlado pelo usuário,
 * gerenciando sua movimentação com normalização diagonal, estado de vida e renderização.
 */
public abstract class Jogador extends Entidade {
    private volatile boolean movimentou_primeira_vez;

    private volatile boolean esta_vivo;

    private volatile boolean movimentando_cima;
    private volatile boolean movimentando_baixo;
    private volatile boolean movimentando_esquerda;
    private volatile boolean movimentando_direita;

    /**
     * Constrói um jogador com as dimensões e velocidade especificadas.
     *
     * @param largura largura do jogador em pixels
     * @param altura altura do jogador em pixels
     * @param velocidade deslocamento base do jogador em pixels por tick
     */
    public Jogador(int largura, int altura, int velocidade) {
        super(largura, altura, velocidade);

        this.esta_vivo = true;

        this.movimentando_cima = false;
        this.movimentando_baixo = false;
        this.movimentando_esquerda = false;
        this.movimentando_direita = false;
    }


    /**
     * Atualiza a posição do jogador de acordo com as direções ativas,
     * ajustando o passo na diagonal e restringindo o deslocamento aos limites do mapa.
     *
     * @param mapa mapa que define os limites de colisão da área jogável
     * @throws IllegalArgumentException se {@code mapa} for nulo
     */
    @Override
    public void movimentar(Mapa mapa) {
        if(mapa == null) {
            throw new IllegalArgumentException("A instância de mapa não pode ser nula");
        }

        boolean movimentando_vertical = (this.movimentando_cima != this.movimentando_baixo);
        boolean movimentando_horizontal = (this.movimentando_esquerda != this.movimentando_direita);

        int passo_movimento = this.velocidade;
        if(movimentando_vertical && movimentando_horizontal) {
            passo_movimento = (int) Math.round(this.velocidade / Math.sqrt(2));
        }

        if(this.movimentando_cima) {
            this.coord_y -= passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_y = mapa.getCoordY();
            }
        }

        if(this.movimentando_baixo) {
            this.coord_y += passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_y = ((mapa.getCoordY() + mapa.getAltura()) - this.altura);
            }
        }

        if(this.movimentando_esquerda) {
            this.coord_x -= passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_x = mapa.getCoordX();
            }
        }

        if(this.movimentando_direita) {
            this.coord_x += passo_movimento;

            if(mapa.checarColisaoRetangulo(this)) {
                this.coord_x = ((mapa.getCoordX() + mapa.getLargura()) - this.largura);
            }
        }


        if(!(this.movimentou_primeira_vez) && (movimentando_horizontal || movimentando_vertical)) {
            this.movimentou_primeira_vez = true;
        }
    }

    /**
     * Posiciona o jogador no centro do mapa e restaura seu estado inicial de vida e movimento.
     *
     * @param mapa mapa utilizado como referência para centralizar o jogador
     */
    public void inicializar(Mapa mapa) {
        this.coord_x = (mapa.getCoordX() + ((mapa.getLargura() - this.largura) / 2));
        this.coord_y = (mapa.getCoordY() + ((mapa.getAltura() - this.altura) / 2));

        this.esta_vivo = true;
        this.movimentou_primeira_vez = false;
        limparMovimento();
    }

    /**
     * Marca o jogador como morto, encerrando sua atividade na partida atual.
     */
    public void morrer() {
        this.esta_vivo = false;
    }

    /**
     * Interrompe todas as flags de movimentação direcional do jogador.
     */
    public void limparMovimento() {
        this.movimentando_cima = false;
        this.movimentando_baixo = false;
        this.movimentando_esquerda = false;
        this.movimentando_direita = false;
    }

    /**
     * Define se o jogador deve se mover para cima.
     *
     * @param pode_mover {@code true} para ativar o movimento para cima; {@code false} para desativar
     */
    public void moverParaCima(boolean pode_mover) {
        this.movimentando_cima = pode_mover;
    }

    /**
     * Define se o jogador deve se mover para baixo.
     *
     * @param pode_mover {@code true} para ativar o movimento para baixo; {@code false} para desativar
     */
    public void moverParaBaixo(boolean pode_mover) {
        this.movimentando_baixo = pode_mover;
    }

    /**
     * Define se o jogador deve se mover para a esquerda.
     *
     * @param pode_mover {@code true} para ativar o movimento para a esquerda; {@code false} para desativar
     */
    public void moverParaEsquerda(boolean pode_mover) {
        this.movimentando_esquerda = pode_mover;
    }

    /**
     * Define se o jogador deve se mover para a direita.
     *
     * @param pode_mover {@code true} para ativar o movimento para a direita; {@code false} para desativar
     */
    public void moverParaDireita(boolean pode_mover) {
        this.movimentando_direita = pode_mover;
    }

    /**
     * Indica se o jogador ainda está vivo na partida.
     *
     * @return {@code true} se o jogador estiver vivo; {@code false} caso contrário
     */
    public boolean getEstaVivo() {
        return this.esta_vivo;
    }

    /**
     * Indica se o jogador já realizou seu primeiro deslocamento desde o início ou reinício da partida.
     *
     * @return {@code true} se o primeiro movimento já ocorreu; {@code false} caso contrário
     */
    public boolean getMovimentouPrimeiraVez() {
        return this.movimentou_primeira_vez;
    }

    /**
     * Desenha a representação visual circular do jogador no contexto gráfico fornecido.
     *
     * @param g2d contexto gráfico 2D utilizado para renderização
     * @throws IllegalArgumentException se {@code g2d} for nulo
     */
    @Override
    public void desenhar(Graphics2D g2d) {
        if(g2d == null) {
            throw new IllegalArgumentException("A instância de g2d não pode ser nula");
        }

        g2d.setColor(Color.BLUE);
        g2d.fillOval(this.coord_x, this.coord_y, this.largura, this.altura);
    }
}