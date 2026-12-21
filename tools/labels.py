"""Change reviewed UTF-8 constants without touching class structure or resource paths."""
from pathlib import Path
import struct,hashlib,sys
labels={
    'c1658ec3e4f7d1810474d53f0e939ab782b2315e7a321956adaac5314b9fc5df': 'Darkfall Roa',
    'd597b593b077bcb834b4d361e3fafe05dd2bc9490143087a901a3be29f86a56b': 'Darkfall Roa item skin selections',
    'c6b6914c05878214655299f5d55d487eba9bbe63a9d5b31497ac34a5a76ba8a5': 'Darkfall Roa item skin selections',
    'e12cf19b5c0612349dbe8c3d03461094a6581650b2b51ac516c02f3cf25f53e2': 'Agon Coffin',
    '13cd310c1a1ff72347db12a7847a95edf4e79be913cc0d5b6b3eef74e3b42107': 'Agon Ship Finishes',
    '0c47b175821139c07df04bd32efa92692fa3aaa68c38d89b5298e98d7b31f018': 'the Scourge of Agon',
    'dda2d5ef360c7b837c9c57e87cf8b7f78b9810d0131abb69f037848316170464': 'the Savage of Agon',
    '39ccfdd5eafba4be20f2c6ac4547c9bb56cba8e30ce1c31f732de18b88284360': 'the Righteous of Agon',
}
def patch(raw):
    if raw[:4]!=bytes.fromhex('cafebabe'):raise ValueError()
    buf=bytearray(raw[:10])
    i,pos=1,10
    while i<int.from_bytes(raw[8:10],'big'):
        tag=raw[pos]
        if tag==1:
            size=int.from_bytes(raw[pos+1:pos+3],'big')
            value=raw[pos+3:pos+3+size]
            replacement=labels.get(hashlib.sha256(value).hexdigest())
            if replacement:value=replacement.encode('ascii')
            buf.extend(struct.pack('>BH',1,len(value))+value)
            pos+=3+size
        else:
            size={3:4,4:4,5:8,6:8,7:2,8:2,9:4,10:4,11:4,12:4,15:3,16:2,17:4,18:4,19:2,20:2}[tag]+1
            buf.extend(raw[pos:pos+size])
            pos+=size
            if tag in (5,6):i+=1
        i+=1
    if pos>=len(raw):raise ValueError()
    return bytes(buf)+raw[pos:]
if __name__=='__main__':
    root,dest=map(Path,sys.argv[1:])
    if dest.exists():raise FileExistsError()
    count=0
    for p in root.rglob('*.class'):
        raw=p.read_bytes()
        updated=patch(raw)
        if raw==updated:continue
        if patch(updated)!=updated:raise ValueError()
        out=dest/p.relative_to(root)
        out.parent.mkdir(parents=True,exist_ok=True)
        out.write_bytes(updated)
        count+=1
    print(count)
