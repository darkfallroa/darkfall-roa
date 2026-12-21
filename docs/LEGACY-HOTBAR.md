# RC16 · RC10 legacy hotbar

| Feature | RC9 | RC10 |
|---|---|---|
| Grid | Ten pages of ten slots. A HUD callback could choose 44 by 44 cells and 20 by 24 headers when modern mode was detected. Legacy requested the original dimensions. | Ten pages of ten slots. Fixed 32 by 32 tiles and 16 by 16 headers from the jar. |
| Spacing | An icon of 32 pixels inside a 44 pixel pitch leaves 12 pixels. The reported irregular spacing was not measured in the native game. | Zero added gap. The stock coordinate helper places consecutive tile origins 32 pixels apart in either orientation. Artwork can have transparent edges. |
| Frames | HUD substitution and extra chrome could be applied at grid and window construction and refresh. | Original gui/border/hotbar/hotbar_tile.dds and dock hinge, skill and sheathed-item textures, including rotated variants. The hotbar border assets and separate GUI tile (182 files total) compared byte-for-byte with the stock extract. |
| Page selection | Custom dock styling hooks on top of the original page controls. | Jar page selector, arrows, state persistence, rotation, expansion and collapse. The expanded view still has 100 cells. |

## Override decisions

- SFWindowHotbar removes eight hotbarSize and three hotbar calls by restoring the entire jar class. This fixes the native size source even while modes change.
- ihr removes three slots callbacks. ihv removes three hotbar callbacks. Neither can register this grid or dock for later restyling. No methods were added to these classes.
- HotbarEntry retains the LocalSlayerServices.activateHotbar interception for special actions. It does not size or draw slots. The shared hjp item renderer retains itemFrame for the modern rim. LocalCombatHud hides that rim in legacy mode and updates visibility on mode changes.
- jbe and juo still handle the separate weapon bar. LocalActionBars still suppresses the native window in modern mode. LocalActionBarLayout, Row, Box, LocalProgressionUI.HotbarIcon, saved choices and the fresh legacy default are unchanged.

## Checks

Run tools/legacy_hotbar.py with the installed client subdirectory. The optional --restore copies the three entries from client-api.jar into a staging copy. All three names are mandatory in LocalUiClassLoader. Removing them raises ClassNotFoundException even with the jar available. LoaderProof runs that loader with only its JNI parent replaced for testing, checks missing files, then checks isolated loading. NativeClassLoader.java belongs only in the separate test output. LegacyProof links methods and exercises every tile coordinate in both orientations. Neither test starts the game.

For visual acceptance, compare a fresh character and one with a saved modern preference. Expand and collapse in cursor mode, rotate, change pages, drag a spell, use number keys and relog. Check that no rim or dock remains after switching modes.
