# Changelog — Primitive Menagerie

## [0.0.0-beta.8] - 2027-01-01 (Minecraft 26.1.2)

### Changed

- **Licencia y créditos**: el JAR incluye ahora los ficheros `LICENSE` y `NOTICE`.

## [0.0.0-beta.7] - 2026-12-31 (Minecraft 26.1.2)

### Changed

- **Textura propia para el Bewitched Tome**, en lugar de la heredada del mod original: grimorio morado con cara en las páginas y un ojo en la tapa. El modelo no cambia.
- **Los 26 huevos generadores**: dibujados de nuevo, cada uno con los rasgos de su criatura.
- **Créditos**: `NOTICE`, `README.md` y la descripción de CurseForge citan también este arte; se mantienen los créditos originales.

### Fixed

- **Bewitched Tome**: las tapas y las hojas giraban sin parar; ahora aletean un poco, como en el mod original.

El fallo se detectó leyendo el código; ni él ni el arte nuevo se han comprobado en juego.

## [0.0.0-beta.6] - 2026-12-31 (Minecraft 26.1.2)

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

## [0.0.0-beta.5] - 2026-12-29 (Minecraft 26.1.2)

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

## [0.0.0-beta.4] - 2026-12-28 (Minecraft 26.1.2)

### Changed

- **Modelos y texturas propios para cinco grupos de criaturas**, en lugar de los heredados de colaboradores del mod original: mercader ambulante, Blazing Juggernaut, slime cerebro, creepers (cohete, festivo y de apoyo) y familia de arañas (madre, cría y cría adulta). Comportamiento, colisiones y animaciones no cambian.
- **Creepers**: cada variante tiene su propia malla; antes compartían una.
- **Arañas**: malla propia con patas articuladas; antes usaban la de vanilla.
- **Aura de los creepers cargados**: usa la malla del aura de vanilla, la que corresponde a su textura.
- **Créditos**: `NOTICE`, `README.md`, la descripción de CurseForge y los metadatos del mod indican que esos modelos y texturas se han sustituido; se mantienen los créditos originales.

## [0.0.0-beta.3] - 2026-12-13 (Minecraft 26.1.2)

### Fixed

- **Cierre del cliente al ver un Brain Slime o un Treasure Slime** (`NullPointerException: Cannot invoke "BrainSlime.getSize()" because "entity" is null` en `getShadowRadius`): el radio de la sombra leía la entidad del estado de render antes de que el modificador global la guardase. Ahora `RenderBrainSlime` y `RenderTreasureSlime` la guardan en su propio `extractRenderState`.
- **Cierre del cliente cuando un Brain Slime se sube a una víctima** (`ClassCastException: ClientLevel cannot be cast to ServerLevel` en `BrainSlime.damageHelmetOrEntity`): el ataque se ejecutaba también en el cliente. Ahora solo se ejecuta en el servidor.

## [0.0.0-beta.2] - 2026-12-02 (Minecraft 26.1.2)

### Fixed

- **Desconexión al entrar al mundo** (`Failed encoding custom payload neoforge:recipe_content`, `Can't encode 'CamouflageToggleRecipe@…'`): las recetas especiales `CamouflageToggleRecipe` y `WonderSapRecipe` usaban `StreamCodec.unit`, que solo codifica una instancia fija, y la receta cargada del JSON era otra. Ahora su codec de red envía la categoría del libro de recetas (`CraftingBookCategory.STREAM_CODEC`). Mismo arreglo que 26.3 `0.0.0-beta.3`.
- **Cierre al crear un Brain Slime** (`Unregistered serializer`): el dato sincronizado del UUID de la víctima usaba un serializador sin registrar. Ahora se registra en el nuevo `PMEntityDataSerializers` (`primitive_menagerie:optional_uuid`).

## [0.0.0-beta.1] - 2026-12-01 (Minecraft 26.1.2)

Primera versión de la línea NeoForge 26.1.2 (`26.1.2.76`, ModDevGradle `2.0.142`, Java 25), adaptada desde NeoForge 26.2 `0.0.0-beta.1` con OpenCode (`deepseek-v4.1-flash`): mismas criaturas, ítems, comercios, idiomas y huevos propios. Requiere Mobweave Core 26.1.2 `0.0.0-beta.2` o superior. Las entradas de abajo son el historial de las otras líneas.

### Changed

- **API de 26.1.2**: `Slime` en `world.entity.monster` (sin paquete `cubemob`); constantes de entidad en `EntityType` (no `EntityTypes`); `Minecraft.screen`; `Items.LIGHT_BLUE_DYE`; `submitMovingBlock` sin color de contorno en el bloque lanzado.
- Los datos (comercios, definiciones de ítem, GameTests, loot, recetas, worldgen) son válidos en 26.1.2 sin cambios.

## [0.0.0-beta.1] - 2026-12-01 (Minecraft 26.2)

Primera versión de la línea NeoForge 26.2 (`26.2.0.57`, ModDevGradle `2.0.142`, Java 25), adaptada desde NeoForge 26.3 `0.0.0-beta.2` con OpenCode (`deepseek-v4.1-flash`): mismas criaturas, ítems, comercios, idiomas y huevos propios. Requiere Mobweave Core 26.2 `0.0.0-beta.2` o superior. Las entradas de abajo son el historial de las líneas 26.3 y 1.21.1.

### Changed

- **API de 26.2**: `PoseStack.mulPose` en vez de `rotate`; `submitModel` con el argumento extra de `CrumblingOverlay`; `swing(hand, boolean)`; `randomTeleport` de 4 argumentos en el Void Eye; la feature del cofre mímico vuelve a registrarse en código (`Feature<NoneFeatureConfiguration>`), porque en 26.2 `worldgen/feature` no es un registro de datos.
- **Config**: `ModConfig.Type.COMMON` (en 26.2 sigue existiendo).
- **Loot**: las tablas de la Araña bebé y del Hombre oveja usan la sintaxis de 26.2 (`functions`/`conditions`).

## [0.0.0-beta.2] - 2026-12-01 (Minecraft 26.3)

### Added

- **Texturas propias para los 26 huevos de generación** (16×16, `textures/item/<criatura>_spawn_egg.png`): arte original creado con Open Design (agente `amr`, `deepseek-v4.1-flash`), con la misma silueta de huevo y los dos colores que cada criatura tenía en 1.21.1, más un dibujo propio por criatura. Los modelos `models/item/*_spawn_egg.json` apuntan ahora a ellas en vez de a `minecraft:item/egg`.
- Comprobado en cliente: carga sin avisos de modelo ni de textura.

## [0.0.0-beta.1] - 2026-12-01 (Minecraft 26.3)

Primera versión de la línea NeoForge 26.3 (`26.3.0.115`, ModDevGradle `2.0.147`, Java 25), portada desde NeoForge 1.21.1 `0.0.0-beta.6` con OpenCode (`deepseek-v4.1-flash`). Requiere Mobweave Core 26.3 `0.0.0-beta.3` o superior (la `beta.2` no arranca en NeoForge 26.3.0.115). Las entradas de abajo son el historial de la línea 1.21.1.

### Changed

- **API de 26.3**: `ResourceLocation` → `Identifier`; entidades con `hurtServer`/`ServerLevel` y guardado con `ValueInput`/`ValueOutput`; render con estados (`EntityRenderState`, `createRenderState`/`extractRenderState`, `SubmitNodeCollector`) y nuevo `PMRenderStateData`; ítems registrados con id, huevos de generación con `Item.Properties#spawnEgg`, armadura con `humanoidArmor`, maza con `ToolMaterial`, comida con `Consumable`; tinte de la armadura de camuflaje con `ItemTintSource`.
- **Datos**: definiciones de ítem en `assets/primitive_menagerie/items/` (42); comercios de aldeano como datos (`villager_trade/`, 110, y `trade_set/`, 24); feature del cofre mímico en `worldgen/feature/`; tablas de loot de entidad propias para la Herramienta embrujada, el Tomo hechizado, el Slime del tesoro, el Trollager, la Araña bebé y el Hombre oveja (antes se fijaban en código).
- **Config**: se registra como `ModConfig.Type.LOCAL` (el antiguo `COMMON` ya no existe).
- **GameTests**: pasan al sistema por registro (`test_function` + instancias); 5 tests.

### Known differences

- Los huevos de generación usan la textura genérica de huevo: en 26.3 sus colores ya no se pueden fijar desde el código.
- El Yeti usa los pasos de la cabra (`COW_STEP` ya no existe) y las capas del Grove Sprite usan `entityCutout` (`entityCutoutNoCull` ya no existe).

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
