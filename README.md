<p align="center">
  <a href="https://github.com/gabrielpm99/FLESH">
    <img src="https://img.shields.io/badge/GitHub-FLESH-181717?style=flat-square&logo=github" alt="GitHub">
  </a>
  <img src="https://img.shields.io/badge/Java-21%2B-ED8B00?style=flat-square&logo=java&logoColor=white" alt="Java 21 ou superior">
</p>

<h1 align="center">
  FLESH
  <br>
  <sub>Forever Lasting Edible Slaughter Harvest</sub>
</h1>

<p align="center">Um jogo 2D de sobrevivência desenvolvido em Java e Swing.</p>

<hr />

## Sobre o jogo

Controle o jogador, consuma monstros para saciar a fome e sobreviva às serras. A partida termina quando o jogador é atingido por uma serra ou fica tempo demais sem se alimentar.

O painel mostra o tempo de sobrevivência, a quantidade de monstros consumidos e o tempo desde a última alimentação. A cada 15 monstros consumidos, um novo estágio é alcançado e mais serras são ativadas.

## Índice

- [Requisitos](#requisitos)
- [Compilação e execução](#compilação-e-execução)
- [Controles](#controles)
- [Testes](#testes)
- [Organização do código](#organização-do-código)

## Requisitos

- JDK 21 ou superior
- Ambiente gráfico compatível com Swing

Não é necessário instalar dependências externas nem usar um gerenciador de build.

## Compilação e execução

### Usando Make

Com GNU Make e um shell compatível com Unix (Linux/macOS, WSL ou Git Bash no Windows), execute a partir da raiz do repositório:

```sh
make            # compila
make run        # compila e inicia o jogo
make debug      # compila e inicia com informações de depuração
make test       # compila e executa os testes
make clean      # remove os arquivos compilados em bin/
```

### Compilação manual

Execute os comandos a partir da raiz do repositório. É necessário ter um JDK 21 ou superior instalado e disponível no `PATH`.

#### Linux e macOS

```sh
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin Main
```

Para iniciar com informações de depuração:

```sh
java -cp bin Main --debug
```

#### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $sources
if ($LASTEXITCODE -ne 0) { throw "A compilação falhou." }
java -cp bin Main
```

Para iniciar com informações de depuração, use:

```powershell
java -cp bin Main --debug
```

## Controles

| Ação | Teclas |
| --- | --- |
| Mover | `W`, `A`, `S`, `D` ou setas |
| Pausar/continuar | `P` |
| Reiniciar a partida | `R` |

O jogador precisa consumir monstros antes de ficar cinco segundos sem se alimentar. Colidir com uma serra encerra a partida. Após o fim, pressione `R` para começar novamente.

## Testes

Os testes usam `assert`. Compile o projeto e execute a partir da raiz do repositório:

```sh
java -ea -cp bin test.MainTest
```

O parâmetro `-ea` é necessário para ativar as verificações dos testes. No Windows PowerShell, o comando é o mesmo.

## Organização do código

- `src/Main.java`: inicialização da aplicação.
- `src/gui/` e `src/input/`: janela, renderização e controles.
- `src/main/`: lógica central da partida.
  - `entidades/`, `jogadores/`, `monstros/`, `serras/` e `mapas/`: objetos e elementos do jogo.
  - `geradores/` e `gerenciadores/`: criação, atualização e controle das entidades.
  - `factories/` e `enums/`: seleção e criação das variantes disponíveis.
  - `regras/`: fome, consumo e tempo de sobrevivência.
- `src/test/`: testes automatizados.
