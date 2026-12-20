# MinerBot — base Fabric 1.21.4

Proyecto inicial de cliente Fabric para Minecraft 1.21.4, Java 21.

## Incluye
- Panel básico (Right Shift).
- Marcar dos esquinas mirando bloques (F6 y F7) y calcular las dimensiones de la región.
- Activar/desactivar el estado del bot (F8).
- Detección de otros jugadores a 8 bloques.
- Al detectar a alguien, detener el estado del bot y enviar el comando configurado (`/home sly`).
- Workflow de GitHub Actions para intentar compilar el JAR automáticamente.

## Todavía NO incluye
- Motor autónomo que rompa bloques.
- Efecto 5x5 real: depende de cómo el servidor implemente el pico y su orientación.
- Movimiento y navegación hasta la mina.
- Minería ordenada por capas y cobertura de todo el volumen.
- Detección fiable de reinicio de la mina desde el cliente.
- Guardado de progreso/configuración.
- Regreso automático después de ejecutar el comando de protección.

No se ha compilado ni probado en Amethyst. El workflow de GitHub Actions es el primer paso para verificar compilación; un build exitoso no demuestra que las funciones autónomas estén implementadas.

## Subir a GitHub
1. Descomprime el ZIP.
2. Crea un repositorio vacío en GitHub.
3. Pulsa **Add file > Upload files** y sube el contenido de la carpeta `MinerBot` (no la carpeta contenedora como una carpeta anidada).
4. Confirma el commit.
5. Abre **Actions**. El workflow `Build MinerBot` intentará compilarlo.
6. Si termina correctamente, abre la ejecución y descarga el artefacto `MinerBot-jar`.

## Controles
- Right Shift: panel.
- F6: primera esquina (apunta a un bloque).
- F7: segunda esquina (apunta a un bloque).
- F8: activar/desactivar estado.

## Configuración
En `src/main/java/net/minerbot/MinerConfig.java`:
- `proximityCommand = "home sly"` (sin `/` internamente).
- `detectionRadius = 8.0`.
- `cooldownTicks = 20L * 30L`.

El servidor debe permitir el comando. El cliente solo puede detectar jugadores que estén cargados y visibles en su mundo.
