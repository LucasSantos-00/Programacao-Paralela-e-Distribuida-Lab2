@echo off
cd /d "%~dp0\..\..\.."
echo ========================================
echo    Minerador de Criptomoedas - Servidor RMI
echo ========================================
echo.
echo Compilando o projeto...
call mvn clean compile
if %ERRORLEVEL% NEQ 0 (
    echo Erro na compilacao!
    pause
    exit /b 1
)
echo.
echo Iniciando o servidor Minerador RMI...
echo Pressione Ctrl+C para encerrar o servidor.
echo.
java -cp target/classes minerador.ServicoMineradorImpl %*
pause

