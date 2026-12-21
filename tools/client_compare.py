import sys,hashlib,subprocess,struct,ctypes,json,collections,shutil
from pathlib import Path
if not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000):raise ctypes.WinError()
def expected(p):
    data=p.read_bytes()
    if p.name!='LocalRayContact.class':return data
    for offset in range(len(data)-21):
        if data[offset]!=33:continue
        if hashlib.sha256(data[offset:offset+21]).hexdigest()=='44fe865e906be54ec77d3a1776ee113b99214b0860271a42866fb57ed2e30864':
            if data[offset-3:offset]!=bytes([1,0,28]):raise ValueError('Unexpected ray message layout')
            return data[:offset-1]+bytes([24])+b'!roa_ray_contact '+data[offset+21:]
    return data
jdk,src,jar,client,out=map(Path,sys.argv[1:])
root=client/'ui-overrides'
targets={p.name.split('$')[0].split('.')[0]:p for p in client.rglob('*.class') if '$' not in p.name}
groups=collections.defaultdict(list)
for stem,p in targets.items():
    f=src/(stem+'.java')
    if f.is_file():groups[struct.unpack('>H',p.read_bytes()[6:8])[0]].append(f)
print(len(targets),[(k,len(v)) for k,v in groups.items()],flush=True)
out.mkdir(exist_ok=True,parents=True)
results={}
for version,files in groups.items():
    pending=[files]
    while pending:
        paths=pending.pop()
        call=[jdk/'bin/javac.exe','-J-XX:ActiveProcessorCount=2','-proc:none','-encoding','UTF-8','-sourcepath',str(out/'no-sources'),'-classpath',str(root)+';'+str(client)+';'+str(jar),'-d',out]
        if version==52:call+=['--release','8']
        result=subprocess.run(call+paths,capture_output=True)
        if result.returncode and len(paths)>1:
            mid=len(paths)//2
            pending.extend((paths[:mid],paths[mid:]))
            continue
        for path in paths:
            stem=path.stem
            target=targets[stem]
            key=target.relative_to(root if target.is_relative_to(root) else client)
            built=out/key
            results[stem]='compile error' if result.returncode or not built.is_file() else 'equal' if built.read_bytes()==expected(target) else 'different'
        Path('local/client-compile.json').write_text(json.dumps(results,indent=2))
print(collections.Counter(results.values()))
if set(results.values())!={'equal'}:sys.exit(1)
for f in out.rglob('*.class'):
    if not any(p.is_file() and expected(p)==f.read_bytes() for p in (root/f.relative_to(out),client/f.relative_to(out))):
        sys.exit('Class mismatch')
if len(results)!=len(list(src.glob('*.java'))):sys.exit('Missing source comparison')
