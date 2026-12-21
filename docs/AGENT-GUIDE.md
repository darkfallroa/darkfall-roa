# Working on Darkfall Roa: the full guide

This is everything a developer needs to make real changes to the game: client, server, data, art and the native engine. It is written as a list of facts and traps, because almost every failed change during development passed its build and its tests and still broke in play, on something only the running game checks.

Read it once before your first change.

Related: [DEVELOPING.md](DEVELOPING.md) (build, run and test commands), [ARCHIVES.md](ARCHIVES.md) (game data and keys), [COMMUNITY-PROMPTS.md](COMMUNITY-PROMPTS.md) (ready prompts).

---

## 1. What the game is made of

**Client** (`client/` in an install)

| Piece | What it is | Can you change it? |
|---|---|---|
| `darkfall.exe` | Native 64-bit game executable (window, renderer start-up, Java host) | Binary only; see §9 |
| `sfmiddleware.dll` | Native engine core: rendering, physics, movement controllers, networking, animation | Binary only; see §9 |
| `sfjniutils.dll` | Bridge between the native engine and Java | Binary only |
| `client-api.jar` | The stock game logic and GUI in Java (obfuscated names) | Yes: decompiled source in `src/client/stock` |
| `ui-overrides/` | Our patched or added Java classes. They load **before** the jar's copies | Yes: source in `src/client/patched` |
| `com/bigpicturegames/loader/LocalUiClassLoader.class` | The loader that decides which override classes are used | Yes, carefully (§3) |
| `data/dfdata.sfai` + `dfdata_NNNN.sfad` | All game content (models, textures, animations, XML, sounds) | Yes: [ARCHIVES.md](ARCHIVES.md) |
| `Data/Dev/dfdata/<path>` | Loose files that win when the archive has no entry for that path | Yes |
| `shadercache/` | Compiled shaders, rebuilt on first start | Never delete by hand |

**Server** (`runtime/` in a server install): six Java processes started by the host app (`src/launcher/World.cs`):

| Service | Role |
|---|---|
| `dbgate` | Database gateway (characters, items, accounts storage) |
| `stats102` | Statistics, skills, character stats |
| `gl300` | Game logic: the world, combat, players. Ticks at 128 Hz |
| `gld101` | Guilds, clans, cities, persistence and save-all |
| `ai400` | Creatures: spawns, AI, pathing, navigation meshes |
| `frontend` | Client connections, login tickets, the TLS gateway hand-off |

Server code comes from three places, loaded in this order: `runtime/overlay/` (our patched classes), `runtime/server-classes/` (the `dfhost` host layer and custom server code), `runtime/test1048.jar` (stock server game logic). Source for all three is in `src/server/`.

Server behaviour switches are Java system properties set by the host app, all named `-Ddfhost.<name>=<value>` (see `World.cs`: AI fixes, netcode clock, combat rules, file locations).

**Accounts and the launcher:** `src/launcher` (C# .NET 8 WPF). One exe runs as the player launcher or the server host app. Accounts are in SQLite behind a TLS gateway on TCP 49570; that is the only port a host forwards.

## 2. Reading the decompiled Java

- The stock code is obfuscated: classes are named like `kay`, `nkh`, `lfp`, methods like `aal`, `bew`. The names are **stable for this build**, so once you have learned one it stays true.
- Package `spenefett.*` kept its real names (game logic framework, GUI framework, chat, inventory, paperdoll, faction war). Start there to find a feature, then follow calls into the obfuscated classes.
- Every class in `src/client/patched` and `src/server/patched` replaces the stock class of the same name. Compare it with the stock file to see what was changed.
- Files marked "Decompiled from the shipped class" may need small hand fixes before they compile (generic types, synthetic accessors, the odd failed method). [DECOMPILE-STATUS.md](DECOMPILE-STATUS.md) lists which ones compile as they are.
- To find where something happens: search the decompiled tree for the text the player sees (message, window title, item name), a log line, or a resource name from the archive (`r_...`, `se_...`, `s_...`).

## 3. Changing Java: the rules that bite

1. **Compile against what is installed, not against the source tree.** Use the installed `ui-overrides` (or the server's overlay and server-classes) plus the game jar as the classpath, and an **empty `-sourcepath`**. Otherwise `javac` silently compiles other half-edited files into your build. `tools/dev/build-java.ps1` does this.
2. **Match the class file version.** Client overrides are Java 21 (class version 65): compile with `--release 21`. Check a server class's version with `javap -v` and match it.
3. **New class names need the loader.** The client loads override classes through `LocalUiClassLoader`. A class it does not know about compiles, passes every test, installs, then throws `NoClassDefFoundError` in play. This includes new nested classes and anonymous classes (`new Runnable() {...}` becomes `Outer$1.class`). A lambda makes no class file. Either put new code inside an existing class, or register the new class as described in [DEVELOPING.md](DEVELOPING.md).
4. **Some installed classes are newer than any source.** Before you replace a patched class, list its members with `javap -c -p` and diff them against the class you built. If your build loses a method, field or call the installed one has, that behaviour silently disappears. Read every missing member and decide.
5. **Never write over a class you have not decompiled from the installed bytes.** If in doubt, decompile the installed `.class` again and start from that.
6. **Run tests with `-ea -Xverify:all`.** When a test fails, read it before changing it: it is often right.
7. **Wrap risky calls in UI code** in `try { ... } catch (RuntimeException | LinkageError e) { log }`. An exception thrown inside a per-frame hook can take the whole hook down.

## 4. Client GUI cheat sheet (obfuscated names)

`gui` is the `SFGuiDarkfall` instance a feature already holds.

| Need | Call |
|---|---|
| Screen width / height | `gui.anux.ovt()` / `gui.anux.ovu()` |
| Frameless container | `kay root = new kay(gui, null, SFPoint.ZERO, new SFSize(w, h));` |
| Add a child | `root.aal(child);` (draw order = add order; add click areas last) |
| Show / remove a container | `gui.anux.aal(root);` / `if (root.ouu()) root.ous();` |
| Hide / show one element | `v.bew(true)` / `v.bew(false)` |
| Move and resize | `v.aaj(x, y, w, h);` |
| Texture | `nkh tex = new nkh(texW, texH, "gui/<folder>/<name>.dds", true, true);` (cache them; never one per frame) |
| Picture | `kvo pic = new kvo(gui, null, new SFPoint(x, y), new SFSize(w, h), tex);` |
| Swap a picture's texture | `pic.aag(otherTex);` |
| Click area | `lfp b = new lfp(gui, null, pos, size, SFControlButton$Mode.Click, hitStyle, ""); b.pti().aaa(true, (ndk) onClick::run);` |
| Is the mouse pointer free? | `gui.mgd()`; enter / leave pointer mode: `gui.aal(true, true)` / `gui.aal(false, true)` |
| Send a chat command to the server | `gui.mfz().aad("say !<command> ...", null, "");` |
| Log | `nhv.aav(5, "MyClass", text);` → `client/logs/native_1.log` as `[java::MyClass]` |

- Item icons are `gui/background/<icon>.dds` (128 px).
- The game can drop pointer mode right after a menu opens. Re-enter once during a short grace period, and close the menu if pointer mode stays lost, or it sticks on screen with no cursor.
- Esc is scan code 1.
- The mouse wheel goes only to the component under the mouse, with no bubbling: a scrolling list needs its own wheel hook.
- Lay screens out on a fixed canvas (1920x1080) and scale by `screenHeight / 1080`.
- Server to client messaging: chat rows with a prefix your client class parses. Client to server: a chat command as above, handled on the server.

## 5. Game data rules

- **Textures must be DXT1/3/5 DDS.** Uncompressed DDS fails to load and **hides the whole object** using it. Check for `Could not load Texture` in `native_1.log`.
- **Mipmaps must not be darker than the top level.** Resizing an RGBA image in one step multiplies colour by alpha; where alpha is a mask, the lower mips go black and the object turns dark at a distance. Resize colour and alpha separately.
- **The client and server resource trees must agree** (`xml-files/gamelogicinfo/resourcetree.xml`). A number that differs shows up as `Class ID ... is invalid` or the wrong thing spawning.
- **Every path you register must exist.** For a new prop, creature or animation, look up each referenced path in the archive and in the server's data. Tests and hashes do not notice a wrong path.
- **Archive volumes stay under 2 GiB** (signed 32-bit offsets).
- **Terrain:** a tile's `xml/terrain/terrain_<tile>.xml` must declare exactly as many subsets (`NumberOfSubsets`, shader entries, subset blocks) as its mesh `mesh/terrain_<tile>.ter` has chunks. Otherwise the ground of that tile is missing and the log says `Could not assemble ... terrain_<tile>.xml`.
- **Shaders** (`.teq`, `.frag`) are compiled by the client at start with its own `d3dx9_39.dll`. A shader that fails hides whatever uses it. Compile every effect that includes the changed file offline first (`fxc.exe /T fx_2_0`, with and without `/D SSAO_ENABLE=1`). `ps_3_0` has 224 float constants; big constant tables fail with X4507.
- The first start after a shader or graphics change compiles effects and can sit at 100% loading for minutes.

## 6. Models and animation

- **One skeleton for every playable race:** 40 bones named `hum_f*` (Mahirim adds 2). Race bodies are 4 parts: `mesh/sfa/<race>_{head,torso,arms,legs}.sfam`. Bone order in the `.sfam` is the track index.
- **In an `.sfas` animation bank, the track number is the bone index.** A partial clip must keep the skeleton's track numbers. Compare with a stock clip before installing.
- Clips run at 30 fps and set **absolute** joint positions and angles. A mesh is fitted onto the game skeleton, never the other way round. A body modelled with different bind angles (collarbones, neck) droops differently under the same clip; compare each bone's bind direction and length with the stock skeleton.
- **Units:** native files are in inches. Weapons and held items are static `.sfm` meshes in the hand bone's frame, grip at the origin.
- **Skinning:** bodies and creatures need 4 bone influences per vertex, smoothed. With 2 influences a dense body tears at the seams while moving, even though still renders look fine. Note the game's standard skinning shader blends 2 bones unless the effect defines 4-weight skinning, and the shadow pass is always 2-bone.
- **Armour and clothes** are painted on the stock body UVs. A body with new UVs needs every texture re-baked.
- **Paperdoll:** the client's `xml-files/common/paperdoll/paperdollitems_<race>.xml` decides what renders. Items are `<SFPaperdollItem ResourceName="r_...">`.
- **Creature chain:** resource tree → `xml-files/object/animation/<name>.xml` → `xml/animations/<name>.xml` (mesh, animation set, collision) → state template (every clip it asks for must exist) → effects in `xml-files/common/specialeffect/effects_for_objects/<name>.xml`. See [ARCHIVES.md](ARCHIVES.md).
- Render a new model or clip offline and look at it from several sides before installing.

## 7. Server work

- **Save before stopping.** Stop the world from the host app (it runs a save-all first; `runtime/logs/gld101.saveall.done` records `result=OK`). Killing the Java processes loses recent progress.
- **AI behaviour switches** (`dfhost.ai.*` in `World.cs`): obstacle steering, corner waypoints, patrol and idle recovery, ground-mob stability, melee and spell release aim, melee contact, caster release. Creature code lives in `ai400`; navigation meshes are built per spawn area.
- **Netcode:** `dfhost.movementClock.*` keeps movement smooth from 0 to 600 ms of latency (player and creature playback, stale-packet rejection). Test movement and combat changes at 0, 300 and 600 ms with the simulator in `tests/`.
- **Admin commands** are chat commands with `!`, gated by account access level. The full list with levels is in [ADMIN.md](ADMIN.md).
- A brand-new server writes a certificate on first start. Players check its fingerprint when adding the server.

## 8. Testing a change in game

1. Build and install into a **separate dev install**, never your only copy. Keep the backup the install tool makes.
2. Start the server; wait until all six services say Running.
3. **Compare logs with the run before, not with zero.** Every session prints some known errors; only new ones are yours. Client: `client/logs/native_1.log`, look for `Could not load Texture`, `Could not find`, `Could not assemble`, `NoClassDefFoundError`, `NoSuchMethodError`, `is invalid`, shader files with errors, and your own `[java::YourClass]` lines. Server: `runtime/logs/<service>.log`.
4. Test in game what you changed, from several angles: close up, from behind, at a distance, with latency.
5. If a file you just wrote is all zero bytes after a crash or power loss, write it again; the PC lost it.
6. Say exactly what was checked and what was not. "Builds and tests pass" is not "works in game".

## 9. The native engine (`darkfall.exe`, `sfmiddleware.dll`)

Their source code was never released and they ship byte-identical to the stock game. To change them:

- Disassemble and decompile with **Ghidra** (free) or another disassembler. The output is C-like pseudo-code without original names; rename functions as you work them out and keep notes.
- **Find code from the Java side:** the JNI exports of `sfjniutils.dll` and `sfmiddleware.dll` show which native functions Java calls; search the Java for the matching `native` methods. Log strings in the binary are the other good entry point.
- **Patch bytes, keep the layout:** change instructions in place or jump to a code cave; never change the size or the exported functions of the DLL. Record every patch (offset, original bytes, new bytes, purpose) in `docs/NATIVE-PATCHES.md` (create it with your first patch), so others can review and reverse it.
- Where possible, prefer a Java-side change or a server switch; they are far easier for the next person.

## 10. Working method that kept changes safe

- **Reproduce first, then fix.** Find the cause in code or logs before changing anything. If the same problem comes back, it is a misdiagnosis: start over from the evidence.
- **Small changes, one at a time**, each with its own rollback.
- **Keep it stock Rise of Agon** unless the change is a bug fix or the community agreed on new content. Say which it is in the pull request.
- **Never commit** personal data, `accounts.db`, logs, save states, certificates, your own keys, or machine paths.


[Command reference](ADMIN.md) · [Compilation results](DECOMPILE-STATUS.md)
