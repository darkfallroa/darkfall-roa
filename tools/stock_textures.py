"""Restore unencoded stock textures in a disposable client data copy."""
from assets import index,read
from pathlib import Path
import sys,bz2,struct,hashlib,json,re

def restore(data,official):
    idx=data/'dfdata.sfai'
    b=idx.read_bytes()
    h=list(struct.unpack_from('<128I',b))
    entries=list(index(data))
    table=bz2.decompress(b'BZh9'+b[h[6]+4:h[6]+h[7]])
    sec=bz2.decompress(b'BZh9'+b[h[3]+4:])
    dropped=[i for i,(n,r) in enumerate(entries) if r[1]==227]
    if len(dropped)!=143 or max(x[0] for x in struct.iter_unpack('<i',sec))>=min(dropped):
        raise ValueError('unexpected volume or secondary references')
    if not all(entries[i][0].rsplit('/',1)[0].endswith('_emoji') for i in dropped):
        raise ValueError('mixed volume')
    with (official.parent/'manifest-complete.jsonl').open(encoding='utf8') as f:
        ref={a['name'].lower().replace(chr(92),'/'):a for a in map(json.loads,f)}
    dest=data/'dfdata_0227.sfad'
    records=bytearray()
    expected=[]
    hashes={}
    with dest.with_suffix('.new').open('xb') as out:
        out.write(bytes(512))
        for i,(n,r) in enumerate(entries):
            if r[1]==227:continue
            row=bytearray(table[i*189:i*189+189])
            a=ref.get(n)
            if (n.startswith('texture/') and a and a['status']=='plain' and not any(r[-2:])
                    and not re.search('logo|loading|splash|login|title|startup',n)):
                p=(official/n).resolve()
                if not p.is_relative_to(official.resolve()):raise ValueError('path')
                raw=p.read_bytes()
                if hashlib.sha256(raw).hexdigest()!=a['sha256']:raise ValueError('stock hash')
                if read(data,r)!=raw:
                    r=(len(raw),227,out.tell(),len(raw),0,0)
                    struct.pack_into('<5IB',row,168,*r)
                    out.write(raw)
                    hashes[n]=a['sha256']
            records.extend(row)
            expected.append((n,r))
        length=out.tell()-512
        out.seek(0)
        out.write(struct.pack('<5I',0x44414653,227,0,512,length))
    packed=b'SFZM'+bz2.compress(records,5)[4:]
    h[5]=len(expected)
    h[7]=len(packed)
    pad=h[3]-h[6]-len(packed)
    if pad<0 or h[6]!=512:raise ValueError('index space')
    updated=struct.pack('<128I',*h)+packed+bytes(pad)+b[h[3]:]
    dest.with_suffix('.new').replace(dest)
    idx.write_bytes(updated)
    if list(index(data))!=expected:raise ValueError('archive records')
    for n,r in expected:
        if r[1]==227 and hashlib.sha256(read(data,r)).hexdigest()!=hashes[n]:raise ValueError('readback')
    from split_textures import split
    split(data)
    print(len(hashes),'stock textures',len(expected),'records')
if __name__=='__main__':restore(*map(Path,sys.argv[1:]))
