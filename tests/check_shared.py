from pathlib import Path
import sys,json,hashlib,xml.etree.ElementTree as ET
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'tools'))
from assets import index,read
key='xml-files/gamelogicinfo/resourcetree.xml'
def registry(data):
    return {e.find('SFName/SFString').get('Value'):int(e.find('SFValue/SFInteger').get('Value')) for e in ET.fromstring(data).iter('SFListItem') if e.find('SFName/SFString') is not None}
def check(root,server,release):
    expected=json.loads((Path(__file__).resolve().parents[1]/'tools/resources14.json').read_text())
    if len(expected)!=818:raise ValueError('Selection')
    for base in [server/'data-view/dfdata',server/'data-overlay']:
        ids=registry((base/key).read_bytes())
        if len(ids)!=4140 or len(set(ids.values()))!=4140:raise ValueError('Server IDs')
        for n,i in ids.items():
            token=hashlib.sha256(n.encode()).hexdigest()
            if token not in expected:continue
            number,digest=expected[token]
            if number!=i:raise ValueError('Renumbered resource')
            if digest and hashlib.sha256((base/'xml-files/server/resource'/(n.lower()+'.xml')).read_bytes()).hexdigest()!=digest:raise ValueError('Definition')
        if expected.keys()-{hashlib.sha256(n.encode()).hexdigest() for n in ids}:raise ValueError('Missing resource')
    client=registry(read(root,dict(index(root))[key]))
    wrong=[n for n,i in ids.items() if client.get(n)!=i]
    collision=[n for n,i in client.items() if i in set(ids.values()) and n not in ids]
    print('Server names',len(ids),'wrong or absent',wrong[:5],'collisions',len(collision),collision[:4])
    if release and (wrong or collision):raise ValueError('Client patch incomplete')
if __name__=='__main__':check(Path(sys.argv[1]),Path(sys.argv[2]),'--release' in sys.argv)
