"""RC16 release checks for stock protocol adapters and saved-world helpers."""
from pathlib import Path
import sys
root=Path(sys.argv[1])
classes=root/'server-classes'
front=(root/'overlay/dfhost/frontend/FrontendHost.class').read_bytes()
for adapter in 'Controllers MovementReplies Notifications Chat Commands Death'.split():
    name='dfhost/proxy/Roa64'+adapter
    if name.encode() not in front:raise ValueError('missing frontend reference '+name)
    if not any((folder/(name+'.class')).exists() for folder in [classes,root/'overlay']):raise ValueError(name)
for name in ['DfFigurineReturn','DfRoa64EquipmentTiming','DfRoa64MountTiming','DfMountRecovery','GraveExpiry','Roa64RecallTiming']:
    if not list(classes.rglob(name+'.class')):raise ValueError(name)
print('Six frontend adapter references and six gameplay helpers verified')
