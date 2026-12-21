"""Restore allowlisted resource identities without importing unrelated descendants."""
from pathlib import Path
from copy import deepcopy
import sys,xml.etree.ElementTree as ET,hashlib,json
KEY='xml-files/gamelogicinfo/resourcetree.xml'
def name(e):return e.find('SFName/SFString').get('Value')
def number(e):return int(e.find('SFValue/SFInteger').get('Value'))
def nodes(t):return {name(x):x for x in t.iter('SFListItem') if x.find('SFName/SFString') is not None}
def merge(server,prior,listing):
    wanted=set(listing.read_text(encoding='utf-8-sig').splitlines())
    if len(wanted)!=818:raise ValueError('Unexpected selection')
    ref=ET.parse(prior/'data-overlay'/KEY)
    source=nodes(ref)
    parents={e:p for p in ref.iter() for e in p}
    evidence={}
    for root in (server/'data-view/dfdata',server/'data-overlay'):
        tree=ET.parse(root/KEY)
        current=nodes(tree)
        def insert(k):
            if k in current:return current[k]
            if k not in wanted:raise ValueError('Missing parent '+k)
            parent=insert(name(parents[source[k]]))
            node=deepcopy(source[k])
            for child in node.findall('SFListItem'):node.remove(child)
            parent.append(node)
            current[k]=node
            return node
        for k in source:
            if k not in wanted:continue
            node=insert(k)
            if number(node)!=number(source[k]):raise ValueError(k)
            rel=Path('xml-files/server/resource')/(k.lower()+'.xml')
            digest=None
            for original in [prior/'data-overlay'/rel,prior/'data-view/dfdata'/rel]:
                if original.is_file():
                    data=original.read_bytes()
                    ET.fromstring(data)
                    (root/rel).write_bytes(data)
                    digest=hashlib.sha256(data).hexdigest()
                    break
            evidence[hashlib.sha256(k.encode()).hexdigest()]=[number(node),digest]
        if len(nodes(tree))!=4140:raise ValueError('Unexpected registry size')
        tree.write(root/KEY,encoding='utf-8',xml_declaration=True)
    print('Names',len(evidence),'definitions',sum(1 for n,h in evidence.values() if h))
    Path('tools/resources14.json').write_text(json.dumps(evidence,sort_keys=True,indent=1))
if __name__=='__main__':merge(*map(Path,sys.argv[1:]))
