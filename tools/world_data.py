import json,sys,ctypes,hashlib,shutil
from pathlib import Path
if not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000):raise ctypes.WinError()
b,dest=map(Path,sys.argv[1:])
base=b/'Original/local/terrain-proof/private-test'
report=json.loads((b/'rollback-report.json').read_bytes())
files={}
for area in ['server/data-view','server/data-overlay','server/config']:
    for p in (base/area).rglob('*'):
        if p.is_file() and not p.is_symlink():files[p.relative_to(base).as_posix()]=p
for key,row in report['recover'].items():
    if key.startswith('server/'):files[key]=Path(row[0])
count=size=restored=0
for k,p in files.items():
    if k in report['introduced'] or k in report['unknown']:continue
    dst=dest/k
    if not dst.resolve().is_relative_to(dest.resolve()):raise ValueError()
    dst.parent.mkdir(parents=True,exist_ok=True)
    if not dst.exists():shutil.copyfile(p,dst)
    if k in report['recover']:
        with dst.open('rb') as f:
            if hashlib.file_digest(f,'sha256').hexdigest()!=report['recover'][k][1]:raise ValueError('hash '+str(count))
        restored+=1
    count+=1;size+=dst.stat().st_size
    if count%1000==0:Path('local/data-progress').write_text(str((count,size,restored)))
print(count,size,restored)
