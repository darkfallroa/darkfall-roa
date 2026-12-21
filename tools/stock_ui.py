"""Restore loader slots in an isolated staging copy, or check an installed copy."""
import sys,zipfile
from pathlib import Path

names = set("""
biw hjs hkc hll hyl hzc hze ich ico icp kuo kvo lcq quc dbo
SFSpecialEffectDamageNumber HotbarEntry aiq ijd qto rva sbc iqt irm isg jrv cpt SFFirstPersonViewManager
cqg hjr hwh ifm ipe iuv jba qqf qye sed sek seo hpz rzd SFComponentVitalstats
SFComponentTargeting ifj dvo cmg cjc SFSpecialEffectBoneAttachPointMesh
axq dho iem ife ifi kof jtn iok jvr kui SFInventoryConstants
""".split())
def apply(client,write=False):
    ui=client/'ui-overrides'
    paths=[p for p in ui.rglob('*.class') if p.stem in names]
    if len(paths)!=len(names):raise ValueError(names-{p.stem for p in paths})
    with zipfile.ZipFile(client/'client-api.jar') as z:
        for p in paths:
            raw=z.read(p.relative_to(ui).as_posix())
            if write:p.write_bytes(raw)
            if raw!=p.read_bytes():raise ValueError(p.name)
    print(len(paths),'stock UI entries verified')
if __name__=='__main__':apply(Path(sys.argv[1]),sys.argv[2:]==['--restore'])
