import sys,json,ctypes,shutil
from ledger import Path,digest
if not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000): raise ctypes.WinError()
root,out=map(Path,sys.argv[1:])
expected=json.loads(Path('local/evidence.json').read_bytes())['client']
if len(expected)!=1816:raise ValueError('incorrect inventory')
sources={}
for p in root.glob('*/installed.json'):
    d=json.loads(p.read_bytes().decode('utf-8-sig'))
    if isinstance(d,dict) and d.get('environment')=='Test' and p.stat().st_mtime_ns<=(root/'player-melee-clock-v4/installed.json').stat().st_mtime_ns:
        for f in d['files']:
            if f['path'] in expected and expected[f['path']]==f['sha256']:
                sources[f['path']]=p.parent/f['path']
total=0
for i,(key,h) in enumerate(expected.items()):
    dst=out/key
    if not dst.resolve().is_relative_to(out.resolve()) or ':' in key: raise ValueError(i)
    dst.parent.mkdir(parents=True,exist_ok=True)
    if not dst.exists():
        src=root/'patch-server/blobs'/h
        if not src.exists(): src=sources[key]
        with src.open('rb') as a,dst.open('xb') as b: shutil.copyfileobj(a,b,4194304)
    if digest(dst)!=h: raise ValueError(i)
    total+=dst.stat().st_size
    Path('local/stage-progress').write_text(f'{i+1} {total}')
if sum(p.is_file() for p in out.rglob('*'))!=len(expected):raise ValueError('unexpected files')
print(len(expected),total)
