# Changelog — Primitive Menagerie

## [0.0.0-beta.6] - 2027-01-01 (Minecraft 26.2, Fabric)

### Changed

- **Licencia y créditos**: el JAR incluye ahora los ficheros `LICENSE` y `NOTICE`.

## [0.0.0-beta.5] - 2026-12-31 (Minecraft 26.2, Fabric)

### Changed

- **Textura propia para el Bewitched Tome**, en lugar de la heredada del mod original: grimorio morado con cara en las páginas y un ojo en la tapa. El modelo no cambia.
- **Los 26 huevos generadores**: dibujados de nuevo, cada uno con los rasgos de su criatura.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también este arte; se mantienen los créditos originales.

### Fixed

- **Bewitched Tome**: las tapas y las hojas giraban sin parar; ahora aletean un poco, como en el mod original.

El fallo se detectó leyendo el código; ni él ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.4] - 2026-12-31 (Minecraft 26.2, Fabric)

### Changed

- **Modelos y texturas propios para otras nueve criaturas**, en lugar de los heredados del mod original: camaleón, dodo, lagarto ratero, acechador de los lirios, espíritu del bosque, mímico, minero perdido, hombre oveja y esqueleto guerrero. Comportamiento y colisiones no cambian.
- **Texturas propias para el slime del tesoro y doce objetos**: huevo de dodo, dodo crudo y asado, los tres huevos misteriosos, huevo de araña y su cáscara, orbe de mímico, tinte de camuflaje, savia maravillosa y maza de duende.
- **Esqueleto guerrero**: malla propia; antes usaba la de vanilla. Ya no se dibuja el casco de cuero con el que aparece.
- **Minero perdido**: una vez rescatado, el pico cuelga detrás de la mochila.
- **Tamaño de textura**: dodo, lagarto ratero y esqueleto guerrero pasan a 64×64; minero perdido y hombre oveja, a 128×64.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también este arte; se mantienen los créditos originales.

### Fixed

- **Alas del dodo**: giraban sin parar; ahora aletean como las de la gallina.
- **Cabeza del hombre oveja**: no seguía la mirada.

Los fallos se detectaron leyendo el código; ni ellos ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.3] - 2026-12-29 (Minecraft 26.2, Fabric)

### Added

- **Maza del goblin visible**: el goblin que lleva una maza la muestra ahora en la mano.

### Changed

- **Modelos y texturas propios para otras seis criaturas**, en lugar de los heredados del mod original: goblin, troll (también petrificado), yeti, arpía, Flame Spewer y Void Eye (también sus rayos). Comportamiento y colisiones no cambian.
- **Tamaño de textura**: el troll pasa a 128×128 y el Flame Spewer a 128×64.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también estos modelos; se mantienen los créditos originales.

### Fixed

- **Postura del troll**: la cabeza, el cuerpo y los brazos se dibujaban a una altura equivocada y el brazo derecho salía dos veces.
- **Brazos del yeti**: el izquierdo estaba siempre en alto y no se movían al andar.
- **Goblin**: unos píxeles sueltos flotaban sobre la cabeza.

Los fallos se detectaron leyendo el código; ni ellos ni los modelos nuevos se han comprobado en juego.

## [0.0.0-beta.2] - 2026-12-28 (Minecraft 26.2, Fabric)

### Changed

- **Modelos y texturas propios para cinco grupos de criaturas**, en lugar de los heredados de colaboradores del mod original: mercader ambulante, Blazing Juggernaut, slime cerebro, creepers (cohete, festivo y de apoyo) y familia de arañas (madre, cría y cría adulta). Comportamiento, colisiones y animaciones no cambian.
- **Creepers**: cada variante tiene su propia malla; antes compartían una.
- **Arañas**: malla propia con patas articuladas; antes usaban la de vanilla.
- **Aura de los creepers cargados**: usa la malla del aura de vanilla, la que corresponde a su textura.
- **Créditos**: `NOTICE`, `README.md`, la descripción de CurseForge y los metadatos del mod indican que esos modelos y texturas se han sustituido; se mantienen los créditos originales.

## [0.0.0-beta.1] - 2026-12-16 (Minecraft 26.2, Fabric)

Primera versión de la línea **Fabric 26.2** (Fabric Loader `0.19.5`, Fabric API `0.161.0+26.2`, Loom `1.17-SNAPSHOT`, Java 25), portada desde la línea Fabric 26.3 `0.0.0-beta.1` y adaptada a la API de Minecraft 26.2 (render `submitModel`, `pose.mulPose`, registro de `Feature` y formato de loot tables/worldgen de 26.2, igual que la línea NeoForge 26.2). Mismas criaturas, ítems, tablas de loot, recetas, profesiones de aldeano, idiomas y recursos que las demás líneas. Requiere Mobweave Core Fabric `0.0.0-beta.3` o superior.

### Changed

- **Migración a Fabric**: entrypoints `ModInitializer` / `ClientModInitializer` (`PrimitiveMenagerie` y `PMClientSetup`), registro directo en los registros de vanilla (`Registry.register`), atributos con `FabricDefaultAttributeRegistry`, payloads con `PayloadTypeRegistry` / `ServerPlayNetworking` / `ClientPlayNetworking`, y eventos de Fabric API (`ServerEntityEvents`, `ServerLivingEntityEvents`, `ServerLifecycleEvents`, `ServerPlayConnectionEvents`, `ClientTickEvents`, `AttackBlockCallback`, `UseBlockCallback`, `BiomeModifications`).
- **Mixins** (`primitive_menagerie.mixins.json`) para los eventos sin equivalente en Fabric API: cambio de objetivo (`MobTargetMixin`), inmunidad a la caída del Rocket Creeper (`LivingEntityFallMixin`) y bloqueo del desmontaje de la Harpy (`EntityStopRidingMixin`).
- **Generación de cofres mímico**: el `neoforge:add_features` de NeoForge se sustituye por `BiomeModifications` sobre el placed feature `primitive_menagerie:mimic_chest` (el archivo NeoForge se conserva en el árbol pero no se empaqueta).
- **Configuración**: `ModConfigSpec` pasa a un JSON en `config/primitive_menagerie.json` con las mismas opciones y valores por defecto.
- **Render states**: `Brain Slime` y `Treasure Slime` guardan la entidad en `PMRenderStateData` (mapa `WeakHashMap` sincronizado) desde su `extractRenderState`, sin usar APIs de render state de Fabric. Se conserva el bloqueo de `attackRiddenEntity()` en cliente en `BrainSlime.tick`.
- **Datos y recursos**: el `entity_data_serializer` propio se registra con `EntityDataSerializers.registerSerializer`; el resto de assets, data, loot tables y traducciones quedan sin cambios.

### Known differences

- Los GameTests de NeoForge (`gametest/**`) no se compilan en Fabric (la verificación de fabricación es solo `./gradlew build`).
