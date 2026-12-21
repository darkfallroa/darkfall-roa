# Game archives and keys

The game's content (models, textures, animations, sounds, XML data) lives in one index plus numbered volumes:

```
client/data/dfdata.sfai            index
client/data/dfdata_0000.sfad …     volumes
client/filekeys.xml                encryption keys
server/runtime/data-view/dfdata/   the server's loose copy of the data it needs
```

## Keys

Entries are encrypted with RC4. The key number is stored per entry; key 0 means not encrypted. The same keys ship in every install as `filekeys.xml`:

| Key | Value |
|---|---|
| 1 | `D5ukgYg5a3f6cYwMkC64lcsDCa5yfD0OuWs5igoc` |
| 2 | `fcrtReSikpIFxsrhrs4hHz40fvJGEKZsrHckdnu1` |
| 3 | `ZkwAXMB9wUIfK6PNRwo0rGi4mqzSasB6c2wdaPza` |
| 4 | `yg5YbIbFUrxmofuECHPa4HhOokx0fY6C9h2REkBf` |

## Format

**Index (`dfdata.sfai`)**

- A 512-byte header. Offset 12 holds the start of the secondary table and offset 28 holds the compressed index length (both little-endian 32-bit).
- From offset 512 comes a bzip2 stream whose `BZh9` magic is replaced by `SFZM`.
- Decompressed, the stream is a list of 189-byte records:

| Bytes | Field |
|---|---|
| 0–159 | File name, NUL-padded, for example `xml-files/gamelogicinfo/resourcetree.xml` |
| 160–183 | Six uint32: asset id, type, uncompressed size, volume number, offset, stored size |
| 185 | Key number (0 = plain) |

**Volume (`dfdata_NNNN.sfad`)**

- A 512-byte header: `SFAD`, the volume number at offset 4, and the data size at offset 16.
- The entry bytes follow the header.

**Reading an entry**

1. Read `stored` bytes at `offset` in volume `volume`.
2. RC4-decrypt them with the entry's key.
3. If `stored < uncompressed`, decompress: `SFZM` means bzip2 with the magic swapped, anything else is zlib.

**Limits:** the game reads offsets as signed 32-bit, so keep every volume under 2 GiB.

## Tool

`tools/archive/sfarchive.py` lists, searches, extracts and replaces entries. It needs Python 3 and nothing else.

```
python tools/archive/sfarchive.py --data "<client>/client/data" info
python tools/archive/sfarchive.py --data "<client>/client/data" list moonbeast
python tools/archive/sfarchive.py --data "<client>/client/data" extract "xml-files/object/animation/*" out/
python tools/archive/sfarchive.py --data "<client>/client/data" replace xml-files/gamelogicinfo/resourcetree.xml my_tree.xml
```

`replace` appends the new bytes unencrypted to the last volume, repoints the index entry and keeps `.orig` backups.

## Adding new files without repacking

When the archive has no entry for a path, the client looks for a loose file at:

```
client/Data/Dev/dfdata/<archive path>
```

So new models, textures and XML can be tested by dropping them there. The server reads its data loose from `runtime/data-view/dfdata/<archive path>`.

## How the pieces connect (creatures as an example)

1. The resource tree (`xml-files/gamelogicinfo/resourcetree.xml`) names each creature and its object file. **The client and server must agree on the numbers in it.** A mismatch shows up as "Class ID … is invalid" or the wrong item spawning.
2. `xml-files/object/animation/<name>.xml` points at the world mesh (`xml/animations/<name>.xml`) and at an animation state template.
3. `xml/animations/<name>.xml` names the mesh (`mesh/sfa/*.sfam`), the animation set (`*.sfas`) and the collision (`collision/partial/*.sfc`).
4. Every clip a state template asks for must exist in the `.sfas`. In a partial clip, the track number is the skeleton's bone index.
5. Effects live in `xml-files/common/specialeffect/effects_for_objects/<name>.xml`.

Textures must be DXT-compressed DDS. Uncompressed DDS fails to load, and the object using it disappears. Check the client log (`client/logs/native_1.log`) for `Could not load Texture` and `Could not find`.
