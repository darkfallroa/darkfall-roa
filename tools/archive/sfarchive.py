#!/usr/bin/env python3
"""Read and patch the Darkfall Roa game archives (dfdata.sfai + dfdata_NNNN.sfad).

Usage (point --data at the client's  client/data  folder or the server's runtime folder):

  python sfarchive.py --data "<install>/client/data" info
  python sfarchive.py --data "<install>/client/data" list  [substring]
  python sfarchive.py --data "<install>/client/data" extract <glob> <out-folder>
  python sfarchive.py --data "<install>/client/data" cat <archive/path.xml>
  python sfarchive.py --data "<install>/client/data" replace <archive/path> <new-file>

Keys are read from filekeys.xml (default: <data>/../filekeys.xml, override with --keys).
See docs/ARCHIVES.md for the format.  'replace' keeps .orig backups of everything it touches.
New files that are not in the archive do not need packing: place them loose (see docs/ARCHIVES.md).
"""
import argparse, bz2, fnmatch, os, re, shutil, struct, sys, zlib

REC = 189          # bytes per index record
NAME = 160         # name field length
HEADER = 512       # index header length


def rc4(key: bytes, data: bytes) -> bytes:
    s = list(range(256)); j = 0
    for i in range(256):
        j = (j + s[i] + key[i % len(key)]) & 255
        s[i], s[j] = s[j], s[i]
    out = bytearray(len(data)); i = j = 0
    for n, byte in enumerate(data):
        i = (i + 1) & 255; a = s[i]; j = (j + a) & 255; b = s[j]
        s[i] = b; s[j] = a
        out[n] = byte ^ s[(a + b) & 255]
    return bytes(out)


def sfzm_decompress(b: bytes) -> bytes:
    """SFZM is a bzip2 stream whose 'BZh9' magic was replaced by 'SFZM'."""
    return bz2.decompress(b'BZh9' + b[4:])


class Archive:
    def __init__(self, data, keys=None):
        self.data = data
        keyfile = keys or os.path.join(data, '..', 'filekeys.xml')
        if not os.path.exists(keyfile):
            keyfile = os.path.join(data, 'filekeys.xml')
        self.keys = {}
        text = open(keyfile, encoding='utf-8', errors='replace').read()
        for tag in re.findall(r'<Key[^>]*>', text):
            i = re.search(r'Index="(\d+)"', tag); v = re.search(r'Value="([^"]+)"', tag)
            if i and v:
                self.keys[int(i[1])] = v[1].encode()
        raw = open(os.path.join(data, 'dfdata.sfai'), 'rb').read()
        self.header = bytearray(raw[:HEADER]); self.raw = raw
        self.index = bytearray(bz2.BZ2Decompressor().decompress(b'BZh9' + raw[HEADER + 4:]))
        self.entries = {}
        for n in range(len(self.index) // REC):
            r = self.index[n * REC:(n + 1) * REC]
            name = r[:NAME].split(b'\0')[0].decode('latin1').lower().replace('\\', '/')
            asset, typ, size, vol, off, stored = struct.unpack('<6I', r[NAME:NAME + 24])
            self.entries[name] = dict(n=n, volume=vol, offset=off, stored=stored, size=size, key=r[185])

    def volume_path(self, v):
        return os.path.join(self.data, 'dfdata_%04d.sfad' % v)

    def read(self, name):
        e = self.entries[name.lower().replace('\\', '/')]
        with open(self.volume_path(e['volume']), 'rb') as f:
            f.seek(e['offset']); b = f.read(e['stored'])
        if e['key']:
            b = rc4(self.keys[e['key']], b)
        if e['stored'] < e['size']:
            b = sfzm_decompress(b) if b[:4] == b'SFZM' else zlib.decompress(b)
        return b

    def replace(self, name, payload: bytes):
        """Append payload (stored plain, unencrypted) to the last volume and repoint the entry."""
        name = name.lower().replace('\\', '/')
        e = self.entries[name]
        last = max(int(m[1]) for m in (re.match(r'dfdata_(\d{4})\.sfad$', f) for f in os.listdir(self.data)) if m)
        vol = self.volume_path(last)
        for p in (vol, os.path.join(self.data, 'dfdata.sfai')):
            if not os.path.exists(p + '.orig'):
                shutil.copyfile(p, p + '.orig')
        with open(vol, 'r+b') as f:
            f.seek(0, 2); off = f.tell()
            if off + len(payload) >= 2 ** 31:
                sys.exit('volume would pass 2 GiB; the game reads signed 32-bit offsets')
            f.write(payload); end = f.tell()
            f.seek(16); f.write(struct.pack('<I', end - HEADER))
        b = e['n'] * REC + NAME
        struct.pack_into('<I', self.index, b + 8, len(payload))   # uncompressed size
        struct.pack_into('<I', self.index, b + 12, last)          # volume
        struct.pack_into('<I', self.index, b + 16, off)           # offset
        struct.pack_into('<I', self.index, b + 20, len(payload))  # stored size
        self.index[e['n'] * REC + 185] = 0                         # key 0 = plain
        comp = b'SFZM' + bz2.compress(bytes(self.index), 9)[4:]
        sec = struct.unpack('<I', self.header[12:16])[0]
        if HEADER + len(comp) > sec:
            sys.exit('index no longer fits before the secondary table')
        struct.pack_into('<I', self.header, 28, len(comp))
        out = bytes(self.header) + comp + b'\0' * (sec - HEADER - len(comp)) + self.raw[sec:]
        open(os.path.join(self.data, 'dfdata.sfai'), 'wb').write(out)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument('--data', required=True, help='folder holding dfdata.sfai')
    ap.add_argument('--keys', help='path to filekeys.xml')
    ap.add_argument('command', choices=['info', 'list', 'extract', 'cat', 'replace'])
    ap.add_argument('args', nargs='*')
    a = ap.parse_args()
    arc = Archive(a.data, a.keys)
    if a.command == 'info':
        vols = sorted({e['volume'] for e in arc.entries.values()})
        print('entries', len(arc.entries), 'volumes', len(vols), 'keys', sorted(arc.keys))
    elif a.command == 'list':
        sub = a.args[0].lower() if a.args else ''
        for n, e in sorted(arc.entries.items()):
            if sub in n:
                print('%10d  %s' % (e['size'], n))
    elif a.command == 'extract':
        pattern, out = a.args[0].lower(), a.args[1]
        count = 0
        for n in sorted(arc.entries):
            if fnmatch.fnmatch(n, pattern):
                p = os.path.join(out, *n.split('/')); os.makedirs(os.path.dirname(p), exist_ok=True)
                open(p, 'wb').write(arc.read(n)); count += 1
        print('extracted', count)
    elif a.command == 'cat':
        sys.stdout.buffer.write(arc.read(a.args[0]))
    elif a.command == 'replace':
        arc.replace(a.args[0], open(a.args[1], 'rb').read())
        check = Archive(a.data, a.keys).read(a.args[0])
        print('replaced' if check == open(a.args[1], 'rb').read() else 'VERIFY FAILED')


if __name__ == '__main__':
    main()
