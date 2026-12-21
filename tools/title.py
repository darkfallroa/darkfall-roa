"""Install a freshly rendered loading surface into the dedicated single-entry volume."""
import hashlib,sys
from pathlib import Path
from assets import index,read
root,dds=map(Path,sys.argv[1:3])
rows=[(name,row) for name,row in index(root) if row[1]==234]
if rows!=[('texture/dds/loading_screen_agon.dds',(8294528,234,512,8294528,0,0))]:
    raise ValueError('unexpected volume layout')
target=root/'dfdata_0234.sfad'
before=target.read_bytes()
new=dds.read_bytes()
if len(before)!=8295040 or len(new)!=8294528 or new[:4]!=b'DDS ' or new[84:88]!=b'DXT5':
    raise ValueError('unexpected texture format')
tmp=target.with_suffix('.staged')
with tmp.open('xb') as out:
    out.write(before[:512])
    out.write(new)
tmp.replace(target)
if read(root,rows[0][1])!=new or target.read_bytes()[:512]!=before[:512]:raise ValueError('readback failed')
print(hashlib.sha256(before).hexdigest(),hashlib.sha256(target.read_bytes()).hexdigest())
