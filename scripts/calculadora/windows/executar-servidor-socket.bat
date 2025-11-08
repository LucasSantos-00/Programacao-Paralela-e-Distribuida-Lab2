@echo off
cd /d "%~dp0\..\..\.."
echo ========================================
echo    Calculadora Remota - Servidor Socket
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
echo Iniciando o servidor Socket...
echo Pressione Ctrl+C para encerrar o servidor.
echo.
java -cp target/classes calculadoraRemota.CalcServer %*
pause

