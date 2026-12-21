"""Preserve offsets of unchanged stored records in an existing split distribution."""
import hashlib,io,json,os,shutil,sys,zipfile
from pathlib import Path

LIMIT=2_000_000_000
base,changes,out=map(Path,sys.argv[1:4])
role=sys.argv[4]
cfg=json.loads((base/(role+'.json')).read_text())
parts=cfg['parts']
out.mkdir(exist_ok=True)
def digest(p):
    with p.open('rb') as f:return hashlib.file_digest(f,'sha256').hexdigest()

class Parts(io.RawIOBase):
    pos=0
    size=sum(p['size'] for p in parts)
    def seek(self,n,whence=0):
        self.pos=[0,self.pos,self.size][whence]+n
        return self.pos
    def tell(self):return self.pos
    def read(self,n=-1):
        n=self.size-self.pos if n<0 else min(n,self.size-self.pos)
        result=bytearray()
        while n>0:
            i,j=divmod(self.pos,LIMIT)
            with (base/parts[i]['name']).open('rb') as f:
                f.seek(j)
                b=f.read(n)
            if not b:raise EOFError()
            result.extend(b)
            self.pos+=len(b)
            n-=len(b)
        return bytes(result)

class Sink:
    touched=set()
    def __init__(self,offset):self.offset=offset
    def tell(self):return self.offset
    def flush(self):pass
    def write(self,b):
        n=len(b)
        while b:
            i,j=divmod(self.offset,LIMIT)
            dest=out/f'DarkfallRoa-{role}-RC17.part{i+1:02}.bin'
            if i not in self.touched:
                if dest.exists():raise FileExistsError(dest)
                if i<len(parts):shutil.copyfile(base/parts[i]['name'],dest)
                else:dest.touch()
                self.touched.add(i)
            with dest.open('r+b') as f:
                f.seek(j)
                written=f.write(b[:LIMIT-j])
            self.offset+=written
            b=b[written:]
        return n

old=zipfile.ZipFile(Parts())
entries=sorted(old.infolist(),key=lambda e:e.header_offset)
# Use an explicit set of complete class directories. Other changes are individual files.
files=json.loads((changes/'files.json').read_bytes())
tail=Sink(old.start_dir)
new=zipfile.ZipFile(tail,'w',allowZip64=True)
new.filelist=[]
oldnames=set()
for i,e in enumerate(entries):
    k=e.filename
    oldnames.add(k)
    p=changes/k
    if k!='files.json' and k in files and (not p.is_file() or digest(p).upper()==files[k]):
        new.filelist.append(e)
        continue
    end=entries[i+1].header_offset if i+1<len(entries) else old.start_dir
    Sink(e.header_offset).write(bytes(end-e.header_offset))
    if k!='files.json' and p.is_file():
        files[k]=digest(p).upper()
        new.writestr(zipfile.ZipInfo(k),p.read_bytes())
    else:files.pop(k,None)
for p in sorted(changes.rglob('*')):
    k=p.relative_to(changes).as_posix()
    if p.is_file() and k not in oldnames:
        files[k]=digest(p).upper()
        new.writestr(zipfile.ZipInfo(k),p.read_bytes())
manifest=json.dumps(files,sort_keys=True)
new.writestr(zipfile.ZipInfo('files.json'),manifest)
new.close()
(changes/'files.json').write_text(manifest)
result=[]
for i in range((tail.offset+LIMIT-1)//LIMIT):
    dest=out/f'DarkfallRoa-{role}-RC17.part{i+1:02}.bin'
    if i not in Sink.touched:os.link(base/parts[i]['name'],dest)
    else:
        with dest.open('r+b') as f:f.truncate(min(LIMIT,tail.offset-i*LIMIT))
    h=digest(dest)
    if i not in Sink.touched and h!=parts[i]['hash']:raise ValueError(dest)
    result.append(dict(name=dest.name,size=dest.stat().st_size,hash=h))
cfg=dict(role=role,url=json.loads(Path('installer/release.json').read_text())['url'],parts=result)
(out/(role+'.json')).write_text(json.dumps(cfg,indent=2))
print(role,len(files),'changed parts',sorted(i+1 for i in Sink.touched))

