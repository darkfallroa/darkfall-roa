# Game data and assets

All of the game's content is available, in two places.

## In this repository: `data/`

Everything that is text, plus the small binary files, laid out by archive path so you can browse, search and change it in a pull request:

| Folder | What it holds |
|---|---|
| `data/client/xml-files/` | Game logic: resource tree, items, crafting, spells, skills, quests, shaders (`.teq`, `.frag`), config |
| `data/client/xml/` | Definitions for audio, buildings, props, terrain, animations, nature, special effects |
| `data/client/translations/` | Every language (`.properties`) |
| `data/client/level/` | Level files (`.lvl`, binary) |
| `data/client/bitmap/`, `veg/`, `texture/` (bitmaps) | Small maps, vegetation placement, legacy bitmaps |
| `data/server/` | Server copies of data files that differ from the client's or exist only on the server: spawns, quests, server resources, middleware config |

`data/client/<path>` is exactly the path inside the client archive, so a file you change can be tested at once as a loose override in `client/Data/Dev/dfdata/<path>` (see [ARCHIVES.md](ARCHIVES.md)). Server files go to the same relative path under `runtime/data-view/dfdata/`.

## On the release page: binary assets

The large binary assets are zipped by type on each release. Each zip mirrors the archive paths, so unpack them over one folder and they line up with `data/client`.

| Zip | Contents |
|---|---|
| `DarkfallRoa-Assets-textures.partNN.zip` | Textures (`.dds`, `.tga`) |
| `DarkfallRoa-Assets-models.partNN.zip` | Meshes and skinned meshes (`.sfm`, `.sfam`, `.x`) |
| `DarkfallRoa-Assets-animations.partNN.zip` | Animation banks (`.sfas`) |
| `DarkfallRoa-Assets-sounds.partNN.zip` | Sounds and music (`.wav`, `.ogg`) |
| `DarkfallRoa-Assets-terrain.partNN.zip` | Terrain meshes and texture maps (`.ter`, `.sftm`) |
| `DarkfallRoa-Assets-collision.partNN.zip` | Collision (`.sfc`) |

The zips are ordinary zip files; a `.part02` is a separate zip, not a continuation.

You can also pull any file straight out of an installed game:

```
python tools/archive/sfarchive.py --data "<install>/client/data" extract "texture/dds/*" out/
```

Java classes inside the archive are not repeated here: their decompiled source is in `src/`. Compiled shader cache files (`.fxc`) are rebuilt by the game and are left out.
