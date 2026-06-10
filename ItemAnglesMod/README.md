# Item Angles

Mod Fabric client-side pentru Minecraft `1.21.5`.

## Ce face

- Schimba local unghiul itemelor vazute in first person.
- Are setari separate pentru `main hand` si `offhand`.
- Merge pe servere vanilla/Paper/Fabric/NeoForge fiindca nu trimite nimic custom la server.
- Salveaza setarile in `config/item-angles.json`.

## Comenzi in joc

```text
/itemangles rotate main x 25
/itemangles rotate offhand z -35
/itemangles move main y -0.15
/itemangles scale offhand 0.85
/itemangles reset main
/itemangles show
```

Main hand poate fi scris `main`, iar offhand poate fi scris `offhand`, `off` sau `left`.

## Build

In acest workspace exista un Java 21 si Gradle portabile descarcate local. Ruleaza:

```powershell
cd ItemAnglesMod
.\build-local.ps1
```

JAR-ul apare in:

```text
ItemAnglesMod/build/libs/item-angles-1.0.0.jar
```

Instaleaza Fabric Loader pentru Minecraft `1.21.5`, pune `Fabric API` si acest JAR in folderul `mods` al clientului.
