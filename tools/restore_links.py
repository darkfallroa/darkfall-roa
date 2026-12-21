from pathlib import Path
import sys,xml.etree.ElementTree as ET
target,prior,listing,out=map(Path,sys.argv[1:])
wanted=set(listing.read_text(encoding='utf-8-sig').splitlines())
def refs(e):return {n.get('Value') for n in e.iter() if n.get('Value','').startswith('r_')}
allowed=refs(ET.parse(target/'gamelogicinfo/resourcetree.xml'))
for rel in ['server/vendor/vendors/slayer_contract_board.xml','server/vendor/vendors/slayer_master_aero.xml','server/resourcecontainers/shop inventory/inv_slayer_aero.xml','common/crafting/resourceattributeinfo.xml','common/crafting/workstationinfo.xml','server/crafting/workstationinfo.xml']:
    src=ET.parse(prior/rel)
    dst=out/rel
    dst.parent.mkdir(parents=True,exist_ok=True)
    if '/crafting/' not in rel:
        if refs(src)-allowed:raise ValueError(rel)
        dst.write_bytes((prior/rel).read_bytes())
    else:
        t=ET.parse(target/rel)
        existing=refs(t)
        for e in src.getroot():
            names=refs(e)
            if (names&wanted)-existing and not names-allowed:t.getroot().append(e)
        print(rel,len((refs(t)-existing)&wanted),len((refs(src)&wanted)-refs(t)))
        t.write(dst,encoding='utf-8',xml_declaration=True)
