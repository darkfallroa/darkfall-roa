from pathlib import Path
import sys,hashlib,json,zipfile,ctypes
ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000)
base=Path(sys.argv[1])
role=sys.argv[2]
root=base/('Darkfall Roa '+role)
out=base/('RC16c '+role)
out.mkdir(exist_ok=True)
parts=[]
class Split:
 f=None
 def flush(self):pass
 def finish(self):
  if self.f:
   self.f.close()
   parts.append(dict(name=Path(self.f.name).name,size=self.size,hash=self.h.hexdigest()))
   self.f=None
 def write(self,data):
  n=len(data)
  while data:
   if not self.f:
    self.f=(out/f'DarkfallRoa-{role}-RC16.part{len(parts)+1:02}.bin').open('xb')
    self.h=hashlib.sha256();self.size=0
   b=data[:2000000000-self.size]
   self.f.write(b);self.h.update(b);self.size+=len(b);data=data[len(b):]
   if self.size==2000000000:self.finish()
  return n
w=Split()
files={}
with zipfile.ZipFile(w,'w',allowZip64=True) as z:
 for path in sorted(root.rglob('*')):
  if path.is_symlink() or path.is_junction():raise ValueError('link')
  k=path.relative_to(root).as_posix()
  if not path.is_file() or k=='files.json':continue
  if path.suffix.lower() in ('.db','.log','.pdb','.dmp','.pfx','.key'):raise ValueError(k)
  info=zipfile.ZipInfo(k,(2000,1,1,0,0,0));info.create_system=0
  h=hashlib.sha256()
  with path.open('rb') as src,z.open(info,'w',force_zip64=True) as dst:
   while b:=src.read(4194304):dst.write(b);h.update(b)
  files[k]=h.hexdigest().upper()
 manifest=json.dumps(files,sort_keys=True)
 z.writestr(zipfile.ZipInfo('files.json',(2000,1,1,0,0,0)),manifest)
w.finish()
(root/'files.json').write_text(manifest)
cfg=json.loads(Path('installer/release.json').read_text())
cfg.update(role=role,parts=parts)
(out/f'{role}.json').write_text(json.dumps(cfg,indent=2))
print(role,len(files),len(parts))
