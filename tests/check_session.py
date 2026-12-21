"""Check an externally captured complete login and mount session without printing private data."""
from pathlib import Path
import re,sys
def check(path,mount_pattern):
    data=path.read_bytes().decode('utf8','replace')
    failures={
        'invalid class':r'class id .*? is invalid',
        'proxy':r'could not convert packet to proxy',
        'texture':r'could not load texture',
        'missing':r'could not find |could not open native file',
        'animation':r'SFAnimationTemplateParser.*error|NullPointerException',
    }
    counts={k:len(re.findall(v,data,re.I)) for k,v in failures.items()}
    print(counts)
    if any(counts.values()) or not re.search(mount_pattern,data,re.I):
        raise ValueError('Session failed or missing mount confirmation')
if __name__=='__main__':check(Path(sys.argv[1]),sys.argv[2])
