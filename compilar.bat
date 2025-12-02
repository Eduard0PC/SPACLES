@echo off
echo Compilando proyecto...
javac -d bin -sourcepath src src/game/*.java

if %errorlevel% equ 0 (
    echo Compilacion exitosa!
    echo Copiando recursos...
    xcopy /E /I /Y src\resources bin\resources >nul
    echo Recursos copiados.
    echo.
    echo Para ejecutar el programa, usa: java -cp bin game.menuu
) else (
    echo Error en la compilacion!
    pause
)

