# FLESH

**Forever Lasting Edible Slaughter Harvest** é um jogo 2D de sobrevivência desenvolvido em Java e Swing.

Controle o jogador, consuma monstros para saciar a fome e sobreviva às serras. A partida termina quando o jogador é atingido por uma serra ou fica tempo demais sem se alimentar.

## Requisitos

- JDK 21 ou superior
- Ambiente gráfico compatível com Swing

Não é necessário instalar dependências externas nem usar um gerenciador de build.

## Compilar e executar

### Linux e macOS

Com GNU Make e um shell Unix, use:

```sh
make            # compila
make jar        # compila e cria FLESH.jar
make run        # compila e inicia o jogo
make debug      # compila e inicia com --debug
make test       # compila e executa os testes
make clean      # remove os arquivos compilados em bin/
```

O Makefile não usa `find`, GNU Make pode ser usado em Linux, macOS e Windows.

### Windows

No Prompt de Comando ou no PowerShell, use o script nativo sem depender de GNU Make:

```bat
make.bat            # compila
make.bat jar        # compila e cria FLESH.jar
make.bat run        # compila e inicia o jogo
make.bat debug      # compila e inicia com --debug
make.bat test       # compila e executa os testes
make.bat clean      # remove os arquivos compilados em bin/
```

No PowerShell, o comando também pode ser escrito como `.\make.bat`.

Também é possível usar GNU Make no Windows (por exemplo, no Git Bash ou em uma instalação nativa); neste caso, os mesmos comandos `make`, `make run`, `make test` e `make clean` são suportados.

O arquivo executável `FLESH.jar` é criado na raiz do projeto. Depois de gerá-lo, você pode iniciá-lo em qualquer plataforma com:

```sh
java -jar FLESH.jar
```

No Windows, execute o mesmo comando no Prompt de Comando ou no PowerShell.

## Compilar e executar manualmente

Se não tiver o Make instalado, use os comandos manuais abaixo. Execute-os a partir da raiz do repositório. É necessário ter um JDK 21 ou superior instalado e disponível no `PATH`.

### Unix (Linux e macOS)

```sh
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin Main
```

Para iniciar com as informações de depuração:

```sh
java -cp bin Main --debug
```

### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $sources
if ($LASTEXITCODE -ne 0) { throw "A compilação falhou." }
java -cp bin Main
```

Para iniciar com as informações de depuração, use:

```powershell
java -cp bin Main --debug
```

## Controles

| Ação | Teclas |
| --- | --- |
| Mover | `W`, `A`, `S`, `D` ou setas |
| Pausar/continuar | `P` |
| Reiniciar a partida | `R` |

O painel exibe o tempo de sobrevivência, a quantidade de monstros consumidos e o tempo desde a última alimentação. Consumir um monstro sacia a fome. O limite sem se alimentar é de cinco segundos.

Ao consumir 15, 30 e 45 monstros, o estágio de consumo aumenta e mais serras são ativadas. Colidir com uma serra encerra a partida. Após o fim, pressione `R` para começar novamente.

## Testes

Os testes do projeto são executados por uma classe Java e usam `assert`. Compile o projeto seguindo as instruções do seu sistema e execute:

Unix (Linux e macOS):

```sh
java -ea -cp bin test.MainTest
```

Windows (PowerShell):

```powershell
java -ea -cp bin test.MainTest
```

O parâmetro `-ea` é necessário para ativar as verificações dos testes.

## Organização do código

- `src/Main.java`: inicialização da aplicação.
- `src/gui/` e `src/input/`: janela, renderização e controles.
- `src/main/`: lógica central da partida.
  - `entidades/`, `jogadores/`, `monstros/`, `serras/` e `mapas/`: objetos e elementos do jogo.
  - `geradores/` e `gerenciadores/`: criação, atualização e controle das entidades.
  - `factories/` e `enums/`: seleção e criação das variantes disponíveis.
  - `regras/`: fome, consumo e tempo de sobrevivência.
- `src/test/`: testes automatizados.
