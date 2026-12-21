from pathlib import Path
import sys,xml.etree.ElementTree as ET
from assets import index,read
root,server=map(Path,sys.argv[1:])
key='xml-files/gamelogicinfo/resourcetree.xml'
def field(e,name):
    v=e.find(name)
    return v.get('Value') if v is not None else None
def name(e):return field(e,'SFName/SFString')
def identity(e):return name(e),field(e,'SFValue/SFInteger')
native=ET.fromstring(read(root,dict(index(root))[key]))
group=next(e for e in native.iter('SFListItem') if name(e)=='r_Figurines Mounts')
mounts={identity(e) for e in group.iter('SFListItem') if field(e,'SFLayerName/SFString')=='LAYER_FIGURINE' and not e.findall('SFListItem')}
parser=lambda p:ET.parse(p,parser=ET.XMLParser(target=ET.TreeBuilder(insert_comments=True)))
for base in [server/'data-view/dfdata',server/'data-overlay']:
    tree=parser(base/key)
    found=set()
    for e in tree.iter('SFListItem'):
        if identity(e) in mounts:
            e.find('SFLayerName/SFString').set('Value','LAYER_FIGURINE')
            found.add(identity(e))
    print(len(found),sorted(found))
    if len(found)!=8:raise ValueError('Expected eight native mounts')
    inv=base/'xml-files/server/resource/inventory_player.xml'
    player=parser(inv)
    container,=player.iter('SFInventory')
    if not container.findall("SFLayer[@LayerName='LAYER_FIGURINE']"):
        ET.SubElement(container,'SFLayer',LayerName='LAYER_FIGURINE',LayerSlotCount='1')
    tree.write(base/key,encoding='utf-8',xml_declaration=True)
    player.write(inv,encoding='utf-8',xml_declaration=True)
