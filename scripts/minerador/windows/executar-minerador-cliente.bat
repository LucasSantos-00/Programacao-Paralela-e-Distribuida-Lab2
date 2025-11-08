@echo off
cd /d "%~dp0\..\..\.."
echo ========================================
echo    Minerador de Criptomoedas - Cliente RMI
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
echo Conectando ao servidor Minerador RMI...
echo.
java -cp target/classes minerador.ClienteMinerador %*
pause

