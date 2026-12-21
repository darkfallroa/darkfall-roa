"""Compare an RC12 archive with its split replacement by ordinal and exact payload."""
from pathlib import Path
import sys,struct,bz2
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'tools'))
from assets import index,read

def tables(folder):
    data=(folder/'dfdata.sfai').read_bytes()
    h=struct.unpack_from('<128I',data)
    return bz2.decompress(b'BZh9'+data[516:512+h[7]]),data[h[3]:]

def compare(old,new):
    a,sa=tables(old)
    b,sb=tables(new)
    if sa!=sb or len(a)!=len(b):raise ValueError('Archive table changes')
    count=moved=0
    for i,((name,x),(key,y)) in enumerate(zip(index(old),index(new),strict=True)):
        at=i*189
        before=a[at:at+189]
        after=b[at:at+189]
        if name!=key:raise ValueError('Index order')
        if x[1]!=227:
            if before!=after:raise ValueError('Unexpected index change '+name)
            continue
        count+=1
        if y[1]==307:
            moved+=1
            if before[:172]+before[180:]!=after[:172]+after[180:]:raise ValueError(name)
        elif before!=after:raise ValueError(name)
        if read(old,x)!=read(new,y):raise ValueError('Texture bytes changed '+name)
    if count!=1725 or not moved:raise ValueError('Unexpected split')
    print(count,'payloads identical,',moved,'moved')
if __name__=='__main__':compare(*map(Path,sys.argv[1:]))
