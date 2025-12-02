@echo off
echo Ejecutando juego...
java -cp bin game.menuu

if %errorlevel% neq 0 (
    echo.
    echo Error al ejecutar. Asegurate de haber compilado primero con compilar.bat
    pause
)

