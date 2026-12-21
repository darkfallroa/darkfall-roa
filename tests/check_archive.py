"""Check native signed seek bounds and the restored BC texture payloads."""
from collections import Counter
import struct, sys
from pathlib import Path
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'tools'))
from assets import index,read

LIMIT = (1<<31)-1

def check(root):
    raw=(root/'dfdata.sfai').read_bytes()
    count=struct.unpack_from('<I',raw,4)[0]
    sizes={p.name:p.stat().st_size for p in root.glob('dfdata_*.sfad')}
    large=[n for n,size in sizes.items() if size>LIMIT]
    bad=[]
    missing=[]
    entries=list(index(root))
    for name,(size,vol,pos,n,flags,key) in entries:
        end=pos+n
        if end>LIMIT:bad.append(name)
        if vol>=count or end>sizes.get(f'dfdata_{vol:04d}.sfad',-1):missing.append(name)
    print(len(sizes),'volumes',len(entries),'entries','oversize',large,'offset overflow',len(bad),'out of volume',len(missing))
    if bad:print('First overflow',bad[0])
    if large or bad or missing or set(sizes)!={f'dfdata_{v:04d}.sfad' for v in range(count)}:
        raise ValueError('Unsafe native archive bounds')
    for v in (227,307,*range(309,count)):
        path=root/f'dfdata_{v:04d}.sfad'
        with path.open('rb') as f:header=struct.unpack('<5I',f.read(20))
        if header!=(0x44414653,v,0,512,sizes[path.name]-512) or sizes[path.name]>1_900_000_000:
            raise ValueError('Bad restoration volume header or size')
    formats=Counter()
    for name,row in entries:
        if row[1] not in (227,307):continue
        b=read(root,row)
        code=b[84:88]
        if b[:4]!=b'DDS ' or code not in (b'DXT1',b'DXT3',b'DXT5') or not struct.unpack_from('<I',b,80)[0]&4:
            raise ValueError('Expected compressed DDS '+name)
        h,w=struct.unpack_from('<II',b,12)
        levels=max(1,struct.unpack_from('<I',b,28)[0])
        if not w or not h or levels>32:raise ValueError(name)
        required=128
        for i in range(levels):
            required+=((w+3)//4)*((h+3)//4)*(8 if code==b'DXT1' else 16)
            w,h=max(1,w//2),max(1,h//2)
        if len(b)<required:raise ValueError('Short mip chain '+name)
        formats[row[1],code.decode()]+=1
    print('Restored DDS',formats)
    if sum(formats.values())!=1725:raise ValueError('Incomplete restoration')
if __name__=='__main__':check(Path(sys.argv[1]))
