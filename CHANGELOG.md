# Changelog — Primitive Menagerie

## [0.0.0-beta.5] - 2026-12-31 (Minecraft 26.3, Forge)

### Changed

- **Textura propia para el Bewitched Tome**, en lugar de la heredada del mod original: grimorio morado con cara en las páginas y un ojo en la tapa. El modelo no cambia.
- **Los 26 huevos generadores**: dibujados de nuevo, cada uno con los rasgos de su criatura.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también este arte; se mantienen los créditos originales.

### Fixed

- **Bewitched Tome**: las tapas y las hojas giraban sin parar; ahora aletean un poco, como en el mod original.

El fallo se detectó leyendo el código; ni él ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.4] - 2026-12-31 (Minecraft 26.3, Forge)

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

## [0.0.0-beta.3] - 2026-12-29 (Minecraft 26.3, Forge)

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

## [0.0.0-beta.2] - 2026-12-28 (Minecraft 26.3, Forge)

### Changed

- **Modelos y texturas propios para cinco grupos de criaturas**, en lugar de los heredados de colaboradores del mod original: mercader ambulante, Blazing Juggernaut, slime cerebro, creepers (cohete, festivo y de apoyo) y familia de arañas (madre, cría y cría adulta). Comportamiento, colisiones y animaciones no cambian.
- **Creepers**: cada variante tiene su propia malla; antes compartían una.
- **Arañas**: malla propia con patas articuladas; antes usaban la de vanilla.
- **Aura de los creepers cargados**: usa la malla del aura de vanilla, la que corresponde a su textura.
- **Créditos**: `NOTICE`, `README.md`, la descripción de CurseForge y los metadatos del mod indican que esos modelos y texturas se han sustituido; se mantienen los créditos originales.

## [0.0.0-beta.1] - 2026-12-14 (Minecraft 26.3, Forge)

Primera versión de la línea **MinecraftForge 26.3** (`forge 66.0.11`, ForgeGradle 7, Java 25), portada desde la línea NeoForge 26.3 `0.0.0-beta.4`. Requiere Mobweave Core 26.3 Forge `0.0.0-beta.2` o superior. Mismo contenido, recursos, idiomas y comportamiento que la línea NeoForge.

### Changed

- **Build**: ForgeGradle 7 y `net.minecraftforge:forge:26.3-66.0.11`; `META-INF/mods.toml` en formato Forge; `archivesName` `primitive_menagerie-26.3-forge-66.0.11`.
- **API de Forge 26.3**: registros con `net.minecraftforge.registries.DeferredRegister`/`RegistryObject` y `ForgeRegistries`; `ForgeConfigSpec`; bus de eventos 7 (`BusGroup` + `Evento.BUS`, cancelación devolviendo `true`); red con `SimpleChannel`/`ChannelBuilder`; modificador de bioma en `data/primitive_menagerie/forge/biome_modifier/` con el tipo `forge:add_features`.
- **Render con estados**: al no existir el evento de modificadores de estado de render en Forge, `PMRenderStateData` recupera la entidad del estado por tipo y posición interpolada.
- **Tintes de ítem**: los `ItemTintSource` (armadura de camuflaje y savia maravillosa) se registran en el mapeador de ids de vanilla durante el arranque del cliente, ya que Forge 26.3 no expone un evento para ellos.
- **Esquila del Hombre oveja**: usa la interfaz vanilla `Shearable` (`readyForShearing`/`shear`), que sustituye a `IForgeShearable`.

### Known differences

- Los GameTests del mod (`gametest/PMEntityLootGameTests`) quedan fuera de la compilación: dependen del `RegisterGameTestsEvent` de NeoForge, que no existe en Forge 26.3. El arranque `runGameTestServer` funciona igualmente.
