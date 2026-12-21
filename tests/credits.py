import sys
from pathlib import Path
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'tools'))
import privacy_check as audit

for value in audit.credit_terms:
    audit.issues.clear()
    audit.scan('test',value)
    assert not audit.issues, audit.issues
for value in [b'dt'+b'majors',audit.credit_paths[1]+b'/other',audit.credit_terms[-1]+b'?foo',
              b'x'+audit.credit_names[1],audit.credit_names[0]+b' dt'+b'majors']:
    audit.issues.clear()
    audit.scan('test',value)
    assert ('test','unapproved attribution') in audit.issues
