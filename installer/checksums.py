from pathlib import Path
import hashlib,json,sys
for folder in map(Path,sys.argv[1:]):
 role=folder.name.split()[-1]
 cfg=json.loads((folder/(role+'.json')).read_text())
 rows=[]
 for name in [f'DarkfallRoa-{role}-Setup.exe',role+'.json']:
  rows.append(hashlib.sha256((folder/name).read_bytes()).hexdigest()+'  '+name)
 for item in cfg['parts']:
  if (folder/item['name']).stat().st_size!=item['size'] or item['size']>=2**31:raise ValueError(item['name'])
  rows.append(item['hash']+'  '+item['name'])
 (folder/'SHA256SUMS.txt').write_text('\n'.join(rows)+'\n',newline='\n')
