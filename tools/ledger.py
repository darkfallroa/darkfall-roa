"""Audit top-level Test receipts. Never infer deletion from a null before field."""
import hashlib,json,sys,ctypes
from pathlib import Path
from collections import Counter,defaultdict

def digest(p):
    with p.open('rb') as stream:
        return hashlib.file_digest(stream,'sha256').hexdigest()

def classify(current,early,late,old):
    if early:
        if late and late[0][0]!=early[-1][1]: return 'boundary gap'
        if not late and current!=early[-1][1]: return 'unrecorded change'
        return 'recorded'
    if late: return 'rollback candidate' if late[0][0] else 'unknown origin'
    return 'older timestamp only' if old else 'unexplained'

def audit(root):
    base=root/'patch-server/history/Test-before-ray-order-c6ad607d9654.json'
    end=(root/'player-melee-clock-v4/installed.json').stat().st_mtime_ns
    start=base.stat().st_mtime_ns
    if start>=end:raise ValueError('invalid receipt order')
    client={f['path']:f['sha256'] for f in json.loads(base.read_bytes())['files']}
    history=defaultdict(list)
    counts=Counter()
    for receipt in sorted(root.glob('*/installed.json'),key=lambda x:x.stat().st_mtime_ns):
        t=receipt.stat().st_mtime_ns
        d=json.loads(receipt.read_bytes().decode('utf-8-sig'))
        if not isinstance(d,dict) or d.get('environment')!='Test':
            counts['other schema in window']+=int(start<t<=end)
            continue
        counts['window receipts']+=int(start<t<=end)
        for row in d['files']:
            key=row['path']
            if Path(key).anchor or '..' in Path(key).parts or ':' in key: raise ValueError('unsafe path')
            before,after=row['before'],row['sha256']
            if key.startswith('client/'):
                if start<t<=end or receipt.parent.name=='client-contact-direct-test':
                    backup=receipt.parent/'runtime-rollback'/key
                    if before and digest(backup)!=before: raise ValueError('rollback mismatch')
                    counts['client events']+=1
                    if client.get(key)!=before: counts['client chain gaps']+=1
                    if digest(receipt.parent/key)!=after: counts['client payload mismatch']+=1
                    client[key]=after
                continue
            history[key].append((before,after,t,receipt.parent))
    live=root/'terrain-proof/desktop-test'
    for p in (live/'server-classes').rglob('*.class'):
        history[p.relative_to(live).as_posix()]
    report={}
    for key,events in history.items():
        p=live/key
        cur=digest(p) if p.is_file() else None
        early=[e for e in events if e[2]<=end]
        late=events[len(early):]
        status=classify(cur,early,late,cur and p.stat().st_mtime_ns<=end)
        target=early[-1][1] if early else late[0][0] if late else cur
        candidates=[p]+[e[3]/key for e in early[-1:]]+[e[3]/folder/key for e in late[:1] for folder in ('runtime-rollback','rollback')]
        found=bool(target and any(x.is_file() and digest(x)==target for x in candidates))
        counts[key.split('/')[0]+' '+status]+=1
        if target and not found: counts['missing candidate']+=1
        report[key]=[status,target,found]
    print(len(client),dict(counts))
    Path('local/evidence.json').write_text(json.dumps(dict(client=client,server=report),indent=2))

if __name__=='__main__':
    if sys.platform=='win32' and not ctypes.windll.kernel32.SetPriorityClass(ctypes.c_void_p(-1),0x4000): raise ctypes.WinError()
    audit(Path(sys.argv[1]))
