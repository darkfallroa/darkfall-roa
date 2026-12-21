"""Apply a supplied client patch, preserving archive names, IDs and unrelated records."""
from assets import index,read
from pathlib import Path
import sys,bz2,struct,hashlib
def apply(root,patch):
    if not patch.is_dir():
        print('No client patch supplied')
        return
    files={p.relative_to(patch).as_posix().lower():p for p in patch.rglob('*') if p.is_file()}
    if not files:raise ValueError('Empty patch')
    idx=root/'dfdata.sfai'
    raw=idx.read_bytes()
    h=list(struct.unpack_from('<128I',raw))
    table=bytearray(bz2.decompress(b'BZh9'+raw[516:512+h[7]]))
    secondary=bytearray(bz2.decompress(b'BZh9'+raw[h[3]+4:h[3]+h[4]]))
    lookup={n:i for i,(n,r) in enumerate(index(root))}
    def save(buf):
        struct.pack_into('<5I',buf,0,0x44414653,h[1],0,512,len(buf)-512)
        with (root/f'dfdata_{h[1]:04d}.sfad').open('xb') as f:f.write(buf)
        h[1]+=1
    buf=bytearray(512)
    for n,p in sorted(files.items()):
        if not p.resolve().is_relative_to(patch.resolve()) or len(n.encode())>=160:raise ValueError(n)
        data=p.read_bytes()
        if len(data)>1899999488:raise ValueError('Volume limit')
        if len(data)+len(buf)>1900000000:
            save(buf)
            buf=bytearray(512)
        i=lookup.get(n)
        if i is None:
            i=h[5]
            table.extend(struct.pack('<160sII21x',n.encode(),h[2],0))
            secondary.extend(bytes([255])*(4*h[2]-len(secondary)))
            secondary.extend(struct.pack('<i',i))
            h[2]+=1
            h[5]+=1
        struct.pack_into('<5IB',table,i*189+168,len(data),h[1],len(buf),len(data),0,0)
        buf.extend(data)
    save(buf)
    a,b=[b'SFZM'+bz2.compress(x,5)[4:] for x in [table,secondary]]
    h[3]=max(h[3],((len(a)+1023)//512)*512)
    h[4],h[7]=len(b),len(a)
    tmp=idx.with_suffix('.next')
    tmp.write_bytes(struct.pack('<128I',*h)+a+bytes(h[3]-512-len(a))+b)
    tmp.replace(idx)
    entries=dict(index(root))
    for n,p in files.items():
        if read(root,entries[n])!=p.read_bytes():raise ValueError(n)
    print('Verified patch files',len(files))
if __name__=='__main__':apply(*map(Path,sys.argv[1:]))
