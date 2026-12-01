<h1 align="center">
  FLESH
  <br>
  <sub>Forever Lasting Edible Slaughter Harvest</sub>
</h1>

<p align="center">Um jogo 2D de sobrevivência desenvolvido em Java e Swing.</p>

<hr />

<p align="center">
  <a href="https://github.com/gabrielpm99/FLESH">
    <img src="https://img.shields.io/badge/GitHub-FLESH-181717?style=flat-square&logo=github" alt="GitHub">
  </a>
  <a href="https://www.java.com/">
    <img src="https://img.shields.io/badge/Java-21%2B-ED8B00?style=flat-square&logo=java&logoColor=white" alt="Java 21 ou superior">
  </a>
</p>

## Sobre o jogo

Controle o jogador, consuma monstros para saciar a fome e sobreviva às serras. A partida termina quando o jogador é atingido por uma serra ou se ficar sem se alimentar.

O painel exibe o tempo de sobrevivência, a quantidade de monstros consumidos e o tempo desde a última alimentação. Conforme monstros são consumidos, novos estágios são alcançados e serras adicionais são ativadas.

## Índice

- [Controles](#controles)
- [Requisitos](#requisitos)
- [Compilação e execução](#compilação-e-execução)
- [Organização do projeto](#organização-do-projeto)
- [Padrão Factory](#padrão-factory)

## Requisitos

- JDK 21 ou superior
- Ambiente gráfico compatível com Swing

Não há dependências externas. É possível compilar com GNU Make ou, no Windows, usar o script `make.bat`.

## Organização do projeto

- `src/Main.java`: inicialização da aplicação.
- `src/gui/` e `src/input/`: janela, renderização e controles.
- `src/main/`: lógica central da partida.
  - `entidades/`, `jogadores/`, `monstros/`, `serras/` e `mapas/`: objetos e elementos do jogo.
  - `geradores/` e `gerenciadores/`: criação, atualização e controle das entidades.
  - `factories/` e `enums/`: criação e seleção das variantes disponíveis.
  - `regras/`: fome, consumo e tempo de sobrevivência.
- `src/test/`: testes automatizados.

## Padrão Factory

O jogo usa o padrão Factory para permitir a criação de novos elementos sem que o código conheça exatamente a nova classe implementada.

Por exemplo, `MapaFactory` e `JogadorFactory` são usadas por `Game` para criar o mapa e o jogador; `MonstroFactory` e `SerraFactory` são usadas pelos respectivos geradores. Depois da criação, o restante do jogo trabalha com os tipos abstratos `Mapa`, `Jogador`, `Monstro` e `Serra`, sem precisar conhecer as classes concretas.

Essa organização centraliza a instanciação dos objetos, reduz o acoplamento entre os componentes e facilita acrescentar variantes sem espalhar condicionais de criação pelo código. Atualmente, mapa, jogador e monstro usam a variante básica, enquanto as serras têm quatro variantes selecionadas pela factory.

## Compilação e execução

Execute os comandos a partir da raiz do repositório.

### Executar diretamente pelo JAR (recomendado)


```sh
java -jar FLESH.jar
```

### GNU Make

Com GNU Make instalado, use estes comandos no Linux, macOS ou Windows. Execute-os na raiz do repositório:

| Comando | O que faz |
| --- | --- |
| `make` | Compila o projeto; equivale a `make compile`. |
| `make compile` | Compila o código e salva as classes em `bin/`. |
| `make jar` | Compila o projeto e empacota as classes em `FLESH.jar`. |
| `make run` | Compila, cria `FLESH.jar` e inicia o jogo. |
| `make test` | Compila o projeto e executa os testes com as verificações ativadas. |
| `make clean` | Remove a pasta `bin/` e o arquivo `FLESH.jar`. |

### Windows sem GNU Make

No PowerShell, execute o script abaixo a partir da raiz do repositório:

| Comando | O que faz |
| --- | --- |
| `./make.bat compile` | Compila o código e salva as classes em `bin/`. |
| `./make.bat jar` | Compila o projeto e empacota as classes em `FLESH.jar`. |
| `./make.bat run` | Compila, cria `FLESH.jar` e inicia o jogo. |
| `./make.bat test` | Compila o projeto e executa os testes com as verificações ativadas. |
| `./make.bat clean` | Remove a pasta `bin/` e o arquivo `FLESH.jar`. |

### Gerar a documentação Javadoc

```sh
javadoc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -d doc -sourcepath src src/Main.java -subpackages config:gui:input:interfaces:main:test
```

## Controles

| Ação | Teclas |
| --- | --- |
| Mover | `W`, `A`, `S`, `D` ou setas |
| Pausar/continuar | `P` |
| Reiniciar a partida | `R` |
