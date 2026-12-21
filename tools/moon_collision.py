from pathlib import Path
import sys,xml.etree.ElementTree as ET
r=Path(sys.argv[1])
key='xml-files/gamelogicinfo/collisionschemeinfolist_for_monsters.xml'
base=r/'data-view/dfdata'
t=ET.parse(base/key)
names={x.get('MeshFileName','').lower() for x in t.getroot()}
for pair in (base/'collision/partial').glob('moonbeast_*.static.sfspherecollectioncollisionscheme.sfc'):
    stem=pair.name.lower().split('.')[0]
    other=pair.with_name(pair.name.lower().replace('.static.','.dynamic.'))
    if not other.exists() or stem+'.xml' in names:continue
    node=ET.SubElement(t.getroot(),'SFCollisionSchemeInfo',MeshFileName=stem+'.xml')
    mapping=ET.SubElement(node,'SFCollisionSchemeMapping',DefaultScheme='true')
    for label in ('Static','Dynamic'):
        v=stem+'.'+label.lower()+'.SFSPHERECOLLECTIONCOLLISIONSCHEME.sfc'
        ET.SubElement(ET.SubElement(mapping,'SF'+label+'CollisionSchemeName'),'SFString',Value=v)
    print(stem)
for folder in [base,r/'data-overlay']:t.write(folder/key,encoding='utf-8',xml_declaration=True)
