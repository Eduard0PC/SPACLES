# SPACLES

**SPACLES** es un juego de acción espacial desarrollado en Java donde el jugador controla una nave espacial que debe enfrentarse a un jefe final (Cthulhu). El juego incluye:

- **Sistema de combate**: Dispara proyectiles para derrotar al jefe
- **Mecánicas de movimiento**: Controla tu nave con las teclas de flecha
- **Sistema de vida**: Tanto el jugador como el jefe tienen barras de vida
- **Pantallas de juego**: Menú principal, pantalla de lore, pantalla de victoria y derrota
- **Efectos de sonido**: Música de fondo y efectos de audio
- **Animaciones**: Sprites animados y efectos visuales

### Controles

- **Flechas del teclado**: Mover la nave (↑ ↓ ← →)
- **Espacio**: Disparar proyectiles

## ¿Como ejecutarlo?

### Requisitos Previos

- **Java JDK** instalado (versión 8 o superior)
- Acceso a la terminal/consola de comandos

### Pasos para Ejecutar por Primera Vez

1. **Abre la terminal** en la carpeta del proyecto:
2. **Compila el proyecto** ejecutando:
   ```bash
   compilar.bat
   ```
   
   O manualmente:
   ```bash
   javac -d bin -sourcepath src src/game/*.java
   xcopy /E /I /Y src\resources bin\resources
   ```

3. **Ejecuta el juego**:
   ```bash
   ejecutar.bat
   ```
   
   O manualmente:
   ```bash
   java -cp bin game.menuu
   ```

4. **¡Disfruta del juego!** 

## Ejecuciones Posteriores

### Si NO has modificado el código

Si solo quieres jugar y no has cambiado ningún archivo `.java`, simplemente ejecuta:

```bash
ejecutar.bat
```

O directamente:
```bash
java -cp bin game.menuu
```

## 📁 Estructura del Proyecto

```
SPACLES/
├── src/
│   ├── game/              # Código fuente del juego
│   │   ├── menuu.java    # Menú principal (punto de entrada)
│   │   ├── GameFrame.java # Ventana principal del juego
│   │   ├── GamePanel.java # Panel de juego
│   │   ├── Nave.java      # Clase de la nave del jugador
│   │   ├── FinalBoss.java # Jefe final
│   │   ├── lore.java      # Pantalla de historia
│   │   ├── win.java       # Pantalla de victoria
│   │   └── muerte.java    # Pantalla de derrota
│   └── resources/         # Recursos del juego
│       ├── img/           # Imágenes y sprites
│       └── media/         # Archivos de audio
├── bin/                   # Archivos compilados (generado automáticamente)
├── compilar.bat           # Script de compilación
├── ejecutar.bat           # Script de ejecución
└── README.md              # Este archivo
```
## Desarrollado por
- Angel Cruz
- Agustin Pech
- Eduardo Poot
- Pablo Santini
- Julian Ramirez

*Musica original por Eduardo Poot*

**¡Diviértete jugando!** 🚀👾

