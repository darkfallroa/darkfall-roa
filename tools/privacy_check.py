"""Offline release audit. Nonzero means findings or incomplete coverage."""
import os,sys,io,zipfile,re,hashlib,sqlite3,ctypes,ipaddress,platform,getpass
from pathlib import Path
if __package__:
    from .assets import index,read
else:
    from assets import index,read

patterns={
'address':rb'(?<![\d.])(?:(?:25[0-5]|2[0-4]\d|1\d\d|[1-9]?\d)\.){3}(?:25[0-5]|2[0-4]\d|1\d\d|[1-9]?\d)(?![\d.])',
'mail':rb'[\w.+-]{1,64}@[\w.-]{1,100}\.[a-z]{2,20}',
'local path':rb'[a-z]:[\\/]',
'key':rb'-----BEGIN [A-Z ]*PRIVATE KEY',
'credential':rb'(?:gh[pousr]_|github_pat_|sk-|xox[baprs]-|Bearer +)[\w.-]{12,}|AKIA[A-Z0-9]{16}',
'webhook':rb'/api/(?:v\d+/)?webhooks?/',
'hardware address':rb'(?:[a-f0-9]{2}[:-]){5}[a-f0-9]{2}'}
patterns.update({
    'obsolete skin comment':rb'darkfall [a-z]{7} native item skin selections',
    'host':rb'(?<![\w-])(?:[a-z0-9-]+\.)+(?:local|lan|internal|home|localhost)(?![\w-])',
    'key material':rb'-----BEGIN (?:OPENSSH |EC |RSA )?(?:CERTIFICATE|PUBLIC KEY)',
    'service token':rb'(?<!\w)[\w-]{23,30}\.[\w-]{6}\.[\w-]{25,64}(?!\w)|eyJ[\w-]{8,}\.[\w-]{8,}\.[\w-]{8,}',
    'network share':rb'\\\\[a-z0-9_.-]{2,63}\\[a-z0-9_$.-]+',
})
compiled={k:re.compile(v,re.I|re.ASCII) for k,v in patterns.items()}
runtime={}
for key,value in [('USERNAME',os.getenv('USERNAME') or getpass.getuser()),('COMPUTERNAME',os.getenv('COMPUTERNAME') or platform.node())]:
    if value:
        runtime[key]=[value.lower().encode(enc) for enc in ('utf8','utf-16-le','utf-16-be')]
issues=set()
def flag(label,reason):
    issues.add((label,reason))
# Match complete attribution strings only. Never skip the rest of a line.
credit_names = (b'Darkfall Infinite', b'DFInfinite')
credit_paths = (b'DFInfiniteOfficial/DFInfinite',)
credit_terms = credit_names + credit_paths + tuple(
    prefix + path for prefix in (b'github.com/', b'https://github.com/') for path in credit_paths)
credit_rx = re.compile(rb'(?<![\w./@-])(?:' + b'|'.join(map(re.escape, credit_terms))
                       + rb')(?![\w/@?#-]|\.[\w])')
blocked_credit = re.compile(rb'dt' + rb'majors|df' + rb'infinite|darkfall[ _-]+infinite|dfuw[ _-]+source', re.I)

def scan(label,data):
    low=data.lower()
    for k,needles in runtime.items():
        if any(v in low for v in needles):flag(label,k)
    def text_scan(chunk):
        if blocked_credit.search(credit_rx.sub(b' ',chunk)):
            flag(label,'unapproved attribution')
        for k,rx in compiled.items():
            if (label,k) in issues:continue
            data_to_check=chunk
            if k=='local path':
                data_to_check=re.sub(rb'(?i)\b(?:https?|ftp)://',b' ',chunk)
            if k=='local path' and label.endswith('.cs'):
                # WPF schema identifiers contain a colon and slashes, but no drive letter.
                for suffix in (b'',b'/presentation'):
                    uri=b'http'+b'://schemas.microsoft.com/winfx/2006/xaml'+suffix
                    data_to_check=data_to_check.replace(b'="'+uri+b'"',b'=""')
            if k=='host':
                # Fully qualified JDK package in import declarations and module export switches.
                data_to_check=re.sub(rb'(?m)(?:^import |--add-exports=java[.]base/)jdk[.]internal[.]org[.]objectweb[.]asm(?:[.]tree)?(?=[.][*];|=ALL-UNNAMED)',b' ',chunk)
            if k=='host' and label.endswith('.java'):
                # Exclude qualified Java symbols outside strings and comments only.
                data_to_check=re.sub(rb'"(?:\\.|[^"\\])*"|//[^\n]*|/\*.*?\*/|\bdfhost\.(?:Home\.\w+|proxy\.\w+\.INTERNAL)\b',
                                     lambda m:m[0] if m[0].startswith((b'"',b'/')) else b' ',data_to_check,flags=re.S)
            if rx.search(data_to_check):flag(label,k)
        if b':' in chunk:
            for hit in re.findall(rb'(?<![\w:])[0-9a-f:]{3,39}(?![\w:])',chunk,re.I):
                if hit.count(b':')<2:continue
                try:ipaddress.IPv6Address(hit.decode())
                except ValueError:continue
                flag(label,'IPv6')
                break
    text_scan(data)
    if b'\0' in data:
        for m in re.finditer(rb'(?:[ -~]\x00){3,}',data):text_scan(m[0][slice(None,None,2)])
        for m in re.finditer(rb'(?:\x00[ -~]){3,}',data):text_scan(m[0][slice(1,None,2)])
def inspect(label,stream,depth=0):
    if depth>8:return flag(label,'nesting limit')
    head=stream.read(32);stream.seek(0)
    tail=b''
    while block:=stream.read(2**20):
        scan(label,tail+block)
        tail=block[-1024:]
    stream.seek(0)
    if head.startswith(b'PK') or zipfile.is_zipfile(stream):
        with zipfile.ZipFile(stream) as archive:
            for i,item in enumerate(archive.infolist()):
                scan(label,item.filename.encode()+item.extra+item.comment)
                try:
                    with archive.open(item) as member:
                        inspect(f'{label}#{i}',member,depth+1)
                except Exception as e:
                    flag(f'{label}#{i}','incomplete '+type(e).__name__)
    elif head.startswith(b'SQLite format 3'):
        stream.seek(0)
        flag(label,'database')
        with sqlite3.connect(':memory:') as db:
            db.deserialize(stream.read())
            db.execute('PRAGMA trusted_schema=OFF')
            for line in db.iterdump():scan(label,line.encode())
    elif head.startswith((b'\x89PNG',b'\xff\xd8',b'GIF8',b'II*',b'MM\0')):
        from PIL import Image
        stream.seek(0)
        im=Image.open(stream)
        scan(label,repr((im.info,dict(im.getexif()))).encode())
    elif head.startswith((b'7z\xbc',b'Rar!',b'\x1f\x8b')):flag(label,'unsupported compression')
def audit(root):
    repo=(root/'.git').exists()
    def candidates(parent):
        for entry in parent.iterdir():
            parts=entry.relative_to(root).parts
            if repo and (parts[0] in {'.git','local','STATUS.md'} or parts[:2] in [('app','obj'),('app','bin')] or '__pycache__' in parts):
                continue
            if entry.is_symlink() or entry.is_junction():flag('tree','link');continue
            if entry.is_dir():yield from candidates(entry)
            else:yield entry
    for p in candidates(root):
        rel=p.relative_to(root)
        if p.is_symlink() or p.is_junction():flag('tree','link');continue
        if not p.is_file():continue
        name=rel.as_posix()
        label=hashlib.sha256(name.encode()).hexdigest()[:16]+(p.suffix.lower() if p.suffix.lower() in ('.java','.cs','.py','.zip','.jar','.dll','.exe','.class','.md') else '')
        scan(label,name.encode())
        if p.suffix.lower() in ('.log','.pdb','.dmp','.pem','.pfx','.key','.db'):flag(label,'excluded type')
        try:
            with p.open('rb') as f:inspect(label,f)
            if p.name=='dfdata.sfai':
                for i,(n,row) in enumerate(index(p.parent)):
                    scan(label,n.encode())
                    if any(row[-2:]):flag(label,'external assets unchecked');continue
                    inspect(f'{label}#{i}',io.BytesIO(read(p.parent,row)))
        except Exception as e:flag(label,'incomplete '+type(e).__name__)
if __name__=='__main__':
    if sys.platform=='win32' and not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000):raise ctypes.WinError()
    root=Path(sys.argv[1])
    if not root.is_dir() or not any(root.iterdir()):sys.exit(2)
    audit(root)
    for row in sorted(issues):print(*row)
    sys.exit(bool(issues))
