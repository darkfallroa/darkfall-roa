from assets import index,read
from pathlib import Path
import sys,xml.etree.ElementTree as ET,copy,re
r,s,out=map(Path,sys.argv[1:])
k='xml-files/gamelogicinfo/resourcetree.xml'
b=read(r,dict(index(r))[k])
def tree(data):
 t=ET.fromstring(data)
 return t,{e.find('SFName/SFString').get('Value'):e for e in t.iter('SFListItem') if e.find('SFName/SFString') is not None}
t,c=tree(b)
st,a=tree((s/k).read_bytes())
def val(e):return e.find('SFValue/SFInteger')
for n,i in [('r_House Building Items','990028'),('r_Special Resource','990029')]:
 assert not any(val(e).get('Value')==i for e in c.values())
 val(c[n]).set('Value',i)
e=c['r_Clan Keep Human u2']
val(e).set('Value','102218')
e.find('SFName/SFString').set('Value','r_Clan Keep human u2')
for n in ['r_Potions Alchemy','r_Scales']:
 g=copy.deepcopy(c['r_Special Resource'])
 for x in g.findall('SFListItem'):g.remove(x)
 g.find('SFName/SFString').set('Value',n)
 val(g).set('Value',val(a[n]).get('Value'))
 g.find('SFDescription/SFString').set('Value',n[2:])
 members=[c[x.find('SFName/SFString').get('Value')] for x in a[n].findall('SFListItem')]
 parent=next(p for p in t.iter() if members[0] in p)
 print(n,parent.find('SFName/SFString').get('Value'),len(members))
 parent.insert(list(parent).index(members[0]),g)
 for x in members:
  next(p for p in t.iter() if x in p).remove(x)
  g.append(x)
print(b[:80])
p=out/k;p.parent.mkdir(parents=True,exist_ok=True)
p.write_bytes(ET.tostring(t,encoding='utf-8',xml_declaration=True))
