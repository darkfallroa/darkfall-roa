"""Split the contiguous RC12 restoration on a staging copy only."""
from pathlib import Path
import sys,bz2,struct,shutil
from assets import index,read

CAP=1_900_000_000

def split(root):
    idx=root/'dfdata.sfai'
    b=idx.read_bytes()
    h=list(struct.unpack_from('<128I',b))
    if h[1]!=307 or h[6]!=512:raise ValueError('Expected RC12 layout')
    table=bytearray(bz2.decompress(b'BZh9'+b[516:512+h[7]]))
    old=root/'dfdata_0227.sfad'
    extra=root/'dfdata_0307.sfad'
    entries=list(index(root))
    cursor=512
    cut=None
    count=0
    for i,(name,(size,vol,pos,n,flags,key)) in enumerate(entries):
        if vol!=227:continue
        if cursor!=pos or size!=n or flags or key:raise ValueError('Unexpected record '+name)
        cursor+=n
        count+=1
        if cursor>CAP and cut is None:cut=pos
        if cut is not None:struct.pack_into('<II',table,189*i+172,307,512+pos-cut)
    if count!=1725 or not cut or cursor!=old.stat().st_size or cursor-cut+512>CAP:
        raise ValueError('Unexpected restoration extent')
    packed=b'SFZM'+bz2.compress(table,5)[4:]
    pad=h[3]-512-len(packed)
    if pad<0:raise ValueError('Insufficient reserved space')
    h[1]=308
    h[7]=len(packed)
    updated=struct.pack('<128I',*h)+packed+bytes(pad)+b[h[3]:]
    def header(v,n):return struct.pack('<5I',0x44414653,v,0,512,n)+bytes(492)
    with old.open('rb') as src,extra.open('xb') as dst:
        src.seek(cut)
        dst.write(header(307,cursor-cut))
        shutil.copyfileobj(src,dst,4<<20)
    if extra.stat().st_size!=512+cursor-cut:raise IOError()
    with old.open('r+b') as dst:
        dst.write(header(227,cut-512))
        dst.truncate(cut)
    idx.write_bytes(updated)
    print('Volume sizes',cut,extra.stat().st_size)
if __name__=='__main__':split(Path(sys.argv[1]))
