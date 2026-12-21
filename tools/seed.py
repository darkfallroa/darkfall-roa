"""Import only audited, hash-pinned authored tables. Never mirror a state folder."""
import hashlib,json,sys
from pathlib import Path

def seed(source,destination):
    entries=json.loads(Path(__file__).with_name('seed.json').read_bytes())
    if len(entries)!=6:raise ValueError('seed manifest changed')
    pending={}
    for name,digest in entries.items():
        if '..' in Path(name).parts or Path(name).anchor or ':' in name:raise ValueError('path')
        path=source/name
        data=path.read_bytes()
        if hashlib.sha256(data).hexdigest()!=digest:raise ValueError('unknown seed version')
        pending[name]=data
    for name,data in pending.items():
        path=destination/name
        path.parent.mkdir(parents=True,exist_ok=True)
        with path.open('xb') as f:f.write(data)

if __name__=='__main__':seed(*map(Path,sys.argv[1:]))
