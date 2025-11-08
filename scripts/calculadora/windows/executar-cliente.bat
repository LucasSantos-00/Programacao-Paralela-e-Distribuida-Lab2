@echo off
cd /d "%~dp0\..\..\.."
echo ========================================
echo    Calculadora Remota - Cliente RMI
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
echo Conectando ao servidor RMI...
echo.
java -cp target/classes calculadoraRemota.CalcClient %*
pause

