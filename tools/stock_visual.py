"""Restore indexed stock content from supplied extracts on a split staging copy."""
import bz2,struct,hashlib,json,sys,zipfile
from pathlib import Path
from collections import Counter
from assets import index,read

def restore(root,official,visual):
    idx=root/'dfdata.sfai'
    b=idx.read_bytes()
    h=list(struct.unpack_from('<128I',b))
    stock=138520
    if h[1]!=308 or h[5]!=157085:raise ValueError('Expected split archive')
    if max(struct.iter_unpack('<i',bz2.decompress(b'BZh9'+b[h[3]+4:]))) >= (stock,):
        raise ValueError('Referenced extension')
    table=bytearray(bz2.decompress(b'BZh9'+b[516:512+h[7]])[:stock*189])
    with (official.parent/'manifest-complete.jsonl').open() as f:
        rows=list(map(json.loads,f))
    if len(rows)!=stock:raise ValueError('Manifest count')
    with zipfile.ZipFile(visual) as z:
        refs={n.split('/dfdata/')[1].lower():z.read(n) for n in z.namelist()
              if '/dfdata/' in n and not n.endswith('/')}
    data=bytearray(512)
    checks={}
    stats=Counter()
    for i,(n,r) in enumerate(index(root)):
        if i>=stock:break
        x=rows[i]
        if n!=x['name'].lower().replace(chr(92),'/'):raise ValueError((i,n))
        if n.startswith('texture/dds/loading_screen_'):continue
        if n in refs:
            payload=refs.pop(n)
            stats[n.split('/')[1]]+=1
        elif (x['volume'],x['offset'],x['stored_size'],x['unknown3'],x['unknown4'])==(r[1],r[2],r[3],r[4],r[5]):
            continue
        else:
            path=(official/n).resolve()
            if not path.is_relative_to(official.resolve()):raise ValueError('Invalid name')
            payload=path.read_bytes()
            if hashlib.sha256(payload).hexdigest()!=x['sha256']:raise ValueError(n)
        if not any(r[-2:]) and read(root,r)==payload:continue
        if r[1] in (227,307):raise ValueError('Unexpected texture delta')
        checks[n]=hashlib.sha256(payload).digest()
        struct.pack_into('<5IB',table,189*i+168,len(payload),308,len(data),len(payload),0,0)
        data.extend(payload)
    if len(data)>1900000000:raise ValueError('Volume limit')
    struct.pack_into('<5I',data,0,0x44414653,308,0,512,len(data)-512)
    packed=b'SFZM'+bz2.compress(table,5)[4:]
    pad=h[3]-512-len(packed)
    if pad<0:raise ValueError('Index capacity')
    h[1],h[5],h[7]=309,stock,len(packed)
    with (root/'dfdata_0308.sfad').open('xb') as f:f.write(data)
    idx.write_bytes(struct.pack('<128I',*h)+packed+bytes(pad)+b[h[3]:])
    actual={n:hashlib.sha256(read(root,r)).digest() for n,r in index(root) if r[1]==308}
    if actual!=checks:raise ValueError('Readback mismatch')
    print(stats,'outside stock index',len(refs),'restored',len(actual),'bytes',len(data))
if __name__=='__main__':restore(*map(Path,sys.argv[1:]))
