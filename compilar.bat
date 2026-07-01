@echo off
echo Compilando projeto...

if not exist "bin" mkdir bin

set JAVAC="C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.6.1\jbr\bin\javac.exe"
set JAVA="C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.2.6.1\jbr\bin\java.exe"

%JAVAC% -encoding UTF-8 -d bin ^
  src\model\TipoJogador.java ^
  src\model\TipoCasa.java ^
  src\model\TipoCarta.java ^
  src\model\AcaoCarta.java ^
  src\model\Imovel.java ^
  src\model\Casa.java ^
  src\model\Jogador.java ^
  src\model\Carta.java ^
  src\estrutura\CasaNode.java ^
  src\estrutura\ListaDuplamenteLigadaCircular.java ^
  src\estrutura\Pilha.java ^
  src\estrutura\Fila.java ^
  src\estrutura\FilaPrisao.java ^
  src\service\Baralho.java ^
  src\service\Historico.java ^
  src\service\Tabuleiro.java ^
  src\service\PrisaoManager.java ^
  src\service\GameService.java ^
  src\util\Entrada.java ^
  src\util\Impressao.java ^
  src\main\Main.java

if %ERRORLEVEL% == 0 (
    echo.
    echo Compilacao bem-sucedida!
    echo.
    echo Iniciando o jogo...
    echo.
    %JAVA% -cp bin main.Main
) else (
    echo.
    echo ERRO na compilacao. Verifique os erros acima.
    pause
)
