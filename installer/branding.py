from pathlib import Path
import io,zipfile,sys
base,app,output=map(Path,sys.argv[1:])
class Parts(io.RawIOBase):
 def __init__(self,paths):
  self.paths=paths;self.pos=0;self.size=sum(p.stat().st_size for p in paths)
 def tell(self):return self.pos
 def seek(self,n,whence=0):self.pos=[0,self.pos,self.size][whence]+n;return self.pos
 def read(self,n=-1):
  n=min(self.size-self.pos,n if n>=0 else self.size)
  b=bytearray()
  while n>0:
   i,off=divmod(self.pos,2000000000)
   with self.paths[i].open('rb') as f:f.seek(off);part=f.read(n)
   if not part:raise EOFError
   self.pos+=len(part);n-=len(part);b.extend(part)
  return bytes(b)
import struct,json,hashlib,gzip,zlib,copy
class Segment(io.BytesIO):
 def __init__(self,start):super().__init__();self.start=start
 def tell(self):return self.start+super().tell()
 def seek(self,pos,whence=0):return self.start+super().seek(pos-self.start if not whence else pos,whence)
for role in ['Client','Server']:
 root=base/('Darkfall Roa '+role)
 old=base/('RC16b '+role)
 dest=base/('RC16c '+role)
 cfg=json.loads((old/(role+'.json')).read_text())
 cfg.update(url=cfg['url'].replace('rc16b','rc16c'),branding=True)
 src=Parts([old/x['name'] for x in cfg['parts']])
 z=zipfile.ZipFile(src)
 entries=[copy.copy(e) for e in z.infolist()]
 files=json.loads(z.read('files.json'))
 if role=='Client':
  name='client/data/dfdata_0234.sfad'
  entry=next(e for e in entries if e.filename==name)
  data=(root/name).read_bytes()
  src.seek(entry.header_offset)
  header=src.read(30)
  start=src.tell()+sum(struct.unpack_from('<HH',header,26))
  part,offset=divmod(start,2000000000)
  assert part==10 and len(data)==entry.file_size and entry.flag_bits&8
  entry.CRC=zlib.crc32(data)
  item=cfg['parts'][part]
  path=dest/item['name']
  with path.open('r+b') as f:
   f.seek(offset);f.write(data)
   assert f.read(4)==b'PK\x07\x08'
   f.write(struct.pack('<I',entry.CRC))
   f.seek(0);item['hash']=hashlib.file_digest(f,'sha256').hexdigest()
  files[name]=hashlib.sha256(data).hexdigest().upper()
 names=['Darkfall Roa.dll','Darkfall Roa.exe']
 i=next(i for i,e in enumerate(entries) if e.filename==names[0])
 assert [e.filename for e in entries[i:i+2]]==names and entries[-1].filename=='files.json'
 a,b,c=entries[i].header_offset,entries[i+2].header_offset,entries[-1].header_offset
 head=Segment(a)
 out=zipfile.ZipFile(head,'w',allowZip64=True)
 out.filelist=entries[:i]
 for name in names:
  data=(app/name).read_bytes()
  files[name]=hashlib.sha256(data).hexdigest().upper()
  info=zipfile.ZipInfo(name,(2000,1,1,0,0,0));info.create_system=0
  out.writestr(info,data)
 shift=head.tell()-b
 for e in entries[i+2:-1]:e.header_offset+=shift;out.filelist.append(e)
 tail=Segment(c+shift)
 out.fp=tail;out.start_dir=tail.tell()
 manifest=json.dumps(files,sort_keys=True).encode()
 out.writestr(zipfile.ZipInfo('files.json',(2000,1,1,0,0,0)),manifest)
 out.close()
 with gzip.GzipFile(filename='',fileobj=(output/(role+'.delta')).open('wb'),mode='wb',mtime=0) as f:
  for start,end,buf in [(a,b,head),(c,src.size,tail)]:
   data=buf.getvalue()
   f.write(struct.pack('<qqi',start,end,len(data))+data)
 (root/'files.json').write_bytes(manifest)
 (dest/(role+'.json')).write_text(json.dumps(cfg,indent=2))
 print(role,a,b,c,shift,flush=True)
