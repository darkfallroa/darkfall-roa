import bz2,struct,sys
from pathlib import Path
def index(root):
    raw=(root/'dfdata.sfai').read_bytes()
    h=struct.unpack_from('<128I',raw)
    table=bz2.decompress(b'BZh9'+raw[h[6]+4:h[6]+h[7]])
    if len(table)!=189*h[5]:raise ValueError('index size')
    for at in range(0,len(table),189):
        name=table[at:at+160].split(b'\0')[0].decode().replace(chr(92),'/').lower()
        yield name,struct.unpack_from('<5IB',table,at+168)
def read(root,row):
    size,vol,pos,n,flags,key=row
    if flags or key:raise ValueError('requires external asset')
    with (root/f'dfdata_{vol:04d}.sfad').open('rb') as f:
        f.seek(pos)
        b=f.read(n)
    if b.startswith(b'SFZM'): b=bz2.decompress(b'BZh9'+b[4:])
    if len(b)!=size: raise ValueError('asset size')
    return b
if __name__=='__main__':
    import io
    from PIL import Image
    root=Path(sys.argv[1])
    for i,(name,row) in enumerate(index(root)):
        if name.endswith(('.dds','.jpg','.png')) and any(k in name for k in ['loading_screen','logo','login','splash']):
            print(i,name[-55:],row[-2:])
            if not any(row[-2:]):
                try:
                    im=Image.open(io.BytesIO(read(root,row)))
                    im.thumbnail((360,225))
                    im.save(f'local/view-{i}.png')
                except (OSError,ValueError): print('decode unavailable')
