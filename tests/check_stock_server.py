from pathlib import Path
import sys,zipfile,hashlib,ctypes,json
ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000)
r,d=map(Path,sys.argv[1:])
exceptions=set()
for l in (Path(__file__).resolve().parents[1]/'docs/STOCK-REVERT.md').read_text(encoding='utf8').splitlines():
 if l.startswith(('world ','xml-files ')) and ' KEEP' in l:exceptions.add(l.split(' ',1)[1].split(' KEEP')[0].rsplit(' ',2)[0])
for archive,sub in [('base','xml-files'),('world','')]:
 z=zipfile.ZipFile(d/(archive+'.zip'))
 ref={n.split('dfdata/'+(sub+'/' if sub else ''))[-1].lower():n for n in z.namelist()if not n.endswith('/')}
 folders=set(k.split('/')[0] for k in ref)
 for label in ('data-view/dfdata','data-overlay'):
  tree=r/label/sub
  actual={p.relative_to(tree).as_posix().lower():p for folder in folders for p in (tree/folder).rglob('*')if p.is_file()}
  errors=[]
  for key in set(actual)|(set(ref) if label.startswith('data-view') else set()):
   if key in exceptions:continue
   if key not in actual or key not in ref or actual[key].read_bytes()!=z.read(ref[key]):errors.append(key)
  print(archive,label,len(actual),len(errors),errors[:2])
  if errors:raise ValueError('unexplained difference')
