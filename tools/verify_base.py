import hashlib,json,sys,ctypes
from pathlib import Path
if sys.platform=='win32':
    if not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000): raise ctypes.WinError()
root=Path(sys.argv[1])
files=json.loads((root/'history/Test-before-ray-order-c6ad607d9654.json').read_bytes())['files']
errors=[]
for i,f in enumerate(files):
    p=root/'blobs'/f['sha256']
    try:
        with p.open('rb') as stream:
            if hashlib.file_digest(stream,'sha256').hexdigest()!=p.name or p.stat().st_size!=f['bytes']:
                errors.append(i)
    except OSError: errors.append(i)
print(len(files),sum(f['bytes'] for f in files),errors[:10],len(errors))
sys.exit(bool(errors))
