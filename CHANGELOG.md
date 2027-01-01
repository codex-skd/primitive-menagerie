# Changelog — Primitive Menagerie

## [0.0.0-beta.6] - 2027-01-01 (Forge 1.21.1)

### Changed

- **Huevos generadores**: los 26 usan colores tomados del arte nuevo de cada criatura.

Los colores nuevos no se han comprobado en juego.

## [0.0.0-beta.5] - 2026-12-31 (Forge 1.21.1)

### Changed

- **Textura propia para el Bewitched Tome**, en lugar de la heredada del mod original: grimorio morado con cara en las páginas y un ojo en la tapa. El modelo no cambia.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también este arte; se mantienen los créditos originales.

### Fixed

- **Bewitched Tome**: las tapas y las hojas giraban sin parar; ahora aletean un poco, como en el mod original.

El fallo se detectó leyendo el código; ni él ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.4] - 2026-12-31 (Forge 1.21.1)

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
- **Slime del tesoro**: la gelatina salía siempre blanca; ahora toma el color del objeto que lleva dentro.

Los fallos se detectaron leyendo el código; ni ellos ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.3] - 2026-12-29 (Forge 1.21.1)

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

## [0.0.0-beta.2] - 2026-12-28 (Forge 1.21.1)

### Changed

- **Modelos y texturas propios para cinco grupos de criaturas**, en lugar de los heredados de colaboradores del mod original: mercader ambulante, Blazing Juggernaut, slime cerebro, creepers (cohete, festivo y de apoyo) y familia de arañas (madre, cría y cría adulta). Comportamiento, colisiones y animaciones no cambian.
- **Creepers**: cada variante tiene su propia malla; antes compartían una.
- **Arañas**: malla propia con patas articuladas; antes usaban la de vanilla.
- **Aura de los creepers cargados**: usa la malla del aura de vanilla, la que corresponde a su textura.
- **Créditos**: `NOTICE`, `README.md`, la descripción de CurseForge y los metadatos del mod indican que esos modelos y texturas se han sustituido; se mantienen los créditos originales.

### Fixed

- **Ojos de las arañas**: los píxeles transparentes de `spider_eyes` eran grises y la capa brillante los sumaba a todo el cuerpo; ahora son negros. Detectado en el código y la textura, sin comprobar en juego.
- **Compilación**: los recursos se procesan antes de compilar; una compilación sobre otra anterior podía dejar el JAR sin clases.

## [0.0.0-beta.1] - 2026-12-01 (Forge 1.21.1)

Primera versión de la línea **Forge 1.21.1** (Forge `52.1.16`, ForgeGradle 6, mappings oficiales, Java 21), portada desde NeoForge 1.21.1 `0.0.0-beta.6` con OpenCode (`deepseek-v4.1-flash`): mismas criaturas, ítems, recetas, comercios, worldgen e idiomas. Requiere Mobweave Core para Forge 1.21.1 `0.0.0-beta.1` o superior. Las entradas de abajo son el historial de la línea NeoForge 1.21.1.

### Changed

- **Capa de loader**: `RegistryObject` y `ForgeRegistries`, `@Mod` con `FMLJavaModLoadingContext`, `ForgeConfigSpec`, red con `SimpleChannel`, `ForgeSpawnEggItem`, `IForgeShearable`, eventos de Forge (`LivingHurtEvent`, `LivingTickEvent`), biome modifier en `data/primitive_menagerie/forge/`, `META-INF/mods.toml` y GameTests con plantilla explícita.
- **Diferencias**: sin pantalla de configuración en el menú de mods (la config y sus claves son las mismas); los comercios usan un `BasicListing` propio (Forge no trae `BasicItemListing`).

## [0.0.0-beta.6] - 2026-12-01

### Added

- **Traducciones completas**: los 12 idiomas de la pauta (`es_es`, `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`) con las mismas claves y el mismo orden que `en_us`. Nuevos: `es_es`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `pl_pl` y `ko_kr`; completados y reordenados: `es_mx`, `ru_ru` (faltaba el Yeti), `ja_jp`, `zh_cn` y `zh_tw` (29 de 42 claves). Traducción hecha con OpenCode (`deepseek-v4.1-flash`), revisada por cobertura y formato, no por hablantes nativos.
- **Claves que faltaban en `en_us`** (42 → 81): nombres de los 26 huevos de generación (se veía la clave en bruto), de 5 entidades (`flame_spit`, `primitive_egg`, `primitive_tnt_primed`, `spider_egg`, `thrown_block`; salían así en los mensajes de muerte) y 8 claves de tooltip.

### Changed

- **Tooltips traducibles**: la armadura de camuflaje, la maza de goblin, la savia maravillosa y el orbe del mímico usaban texto fijo en inglés (`Component.literal`); ahora usan `Component.translatable` con claves `tooltip.primitive_menagerie.*`.

### Removed

- **`tr_tr`**: idioma fuera de la pauta del grupo (estaba incompleto, 29 de 42 claves).

## [0.0.0-beta.5] - 2026-11-25

### Fixed

- **Caída del servidor al morir criaturas**: Herramienta embrujada, Tomo hechizado, Slime del tesoro y Trollager devolvían `null` en `getDefaultLootTable()`, lo que provoca un `NullPointerException` en `LivingEntity.dropFromLootTable` (1.21.1) y cierra el servidor al matarlas. Ahora devuelven una tabla de loot vacía (`entities/empty`); el botín propio (`dropCustomDeathLoot`) no cambia.
- **Sonidos registrados tarde**: `PMSoundEvents` se inicializaba después del evento de registro y lanzaba `Cannot register new entries to DeferredRegister after RegisterEvent has been fired` la primera vez que una criatura reproducía un sonido propio (p. ej. la muerte del Trollager). Ahora se fuerza su carga junto a `PMItems` y `PMEntities`.

### Added

- 4 GameTests (`PMEntityLootGameTests`) que matan cada una de esas criaturas y comprueban que no hay excepción y que los ítems sujetos se sueltan.

## [0.0.0-beta.4] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [0.0.0-beta.3] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [0.0.0-beta.2] - 2026-10-18

Publicada en CurseForge (fichero 9240567), ya sobre NeoForge 21.1.259.

### Fixed

- Modelos de ítem de los 26 huevos de generación, que faltaban y daban avisos al cargar modelos en el cliente.

### Changed

- NeoForge 21.1.249 → 21.1.259 (rama nueva) y jar de `mobweave_core` recompilado para 21.1.259.

## [0.0.0-beta.1] - 2026-10-14

Primera versión publicada en CurseForge (fichero 9184679, NeoForge 21.1.249).

- Port de Primitive Mobs 1.2.3 (1.12.2, Daveyx0, CC BY-NC 3.0) a NeoForge 1.21.1, ~16.300 líneas de Java sobre Mobweave Core: **30 criaturas** (19 hostiles y 7 pasivas/neutrales, más 4 proyectiles y el huevo de araña), 21 modelos vanilla (`ModelPart`/`LayerDefinition`), renderers y capas, 7 ítems reales (armadura de camuflaje con color, tinte, maza de goblin, savia, huevos, orbe del mímico, comida de dodo), 9 recetas (2 especiales), tablas de loot, 29 entradas de spawn, profesiones y comercio de aldeanos, generación de cofres mímico, red como payloads, sonidos, texturas y lang en 7 idiomas.
- `build` y `runServer` verificados (el servidor arranca limpio con todos los datos). **No probado in-game**: IA, renders, spawns, comercio y generación quedan pendientes de prueba en cliente.
- No portado: integraciones con Dynamic Trees y JER, GUI de config de Forge, texturas de bloques "cinder" que el original no usaba, iconos de entidad del original. Ver `docs/PORT_NOTES.md` para las simplificaciones por criatura.
- Tabla de ids viejos → nuevos en `docs/IDS_PRIMITIVEMOBS.md`.
