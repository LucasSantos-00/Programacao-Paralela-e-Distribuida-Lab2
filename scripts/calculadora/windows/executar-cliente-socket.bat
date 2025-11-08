@echo off
cd /d "%~dp0\..\..\.."
echo ========================================
echo    Calculadora Remota - Cliente Socket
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
echo Conectando ao servidor Socket...
echo.
java -cp target/classes calculadoraRemota.CalcClientSocket %*
pause

