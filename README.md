# AlienJump 2D

Juego de plataformas 2D con Java y libGDX. Recorre cuatro niveles, recoge monedas y utiliza potenciadores para superar enemigos y trampas.

## Tecnologías utilizadas

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![libGDX](https://img.shields.io/badge/libGDX-E74C3C?style=for-the-badge)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Tiled](https://img.shields.io/badge/Tiled-5BA200?style=for-the-badge&logo=tiled&logoColor=white)

## Funcionalidades

- Tres personajes con distintas velocidades y capacidades de salto.
- Cuatro niveles diseñados en Tiled y tres dificultades.
- Enemigos con comportamiento de patrulla: babosas, abejas y caracoles.
- Potenciadores de vida extra, invencibilidad y salto.
- Sistema de vidas, puntuación y ranking local de las diez mejores partidas.
- Menús de selección, pausa y ajustes de música y efectos de sonido.

## Organización

El módulo `core` contiene la lógica del juego, las pantallas, los personajes y los gestores de recursos, audio y niveles. El módulo `lwjgl3` permite ejecutarlo en escritorio.

Los mapas, imágenes y sonidos se encuentran en `assets/`. El ranking y las preferencias se guardan mediante Preferences de libGDX.

## Controles

| Tecla | Acción |
| --- | --- |
| ← / → | Moverse |
| Espacio | Saltar |
| Esc | Pausar o reanudar |

## Instalación y ejecución

Requiere JDK 21.

```bash
git clone https://github.com/NereaTM/AlienJump2D-libGDX.git
cd AlienJump2D-libGDX
```

```powershell
.\gradlew.bat lwjgl3:run
```
