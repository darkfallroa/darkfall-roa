"""Read original skill assets and restore trainer data on a disposable staging copy."""
from pathlib import Path
import sys,base64,xml.etree.ElementTree as ET
from assets import index,read

TREE='gamelogicinfo/skilltree.xml'
RULES='gamelogicinfo/skilltrainingrules.xml'
LAYOUT='client/gui/skilllayouttree.xml'

def value(x,path='SFName/SFString'):
    e=x.find(path)
    return e.get('Value','') if e is not None else ''

def nodes(t):
    return {value(x):x for x in t.iter('SFListItem')}

def visible(x):
    return value(x,'SFShowInGui/SFBool').upper()=='TRUE'

def expression(req,op='A'):
    parts=[]
    for child in req if req is not None else []:
        if child.tag=='ResourceRequirement':
            continue
        if child.tag=='CompositeRequirement':
            token=expression(child.find('Requirements'),'O')
            if token:parts.append(token)
            continue
        code,key,amount={'SkillRequirement':('S','SkillTypeName','SkillLevel'),
                         'AttribRequirement':('T','AttributeTypeName','AttributeValue')}[child.tag]
        encoded=base64.urlsafe_b64encode(child.findtext(key).encode()).decode().rstrip('=')
        parts.append(','.join([code,encoded,child.findtext(amount)]))
    if len(parts)>1:parts.append(op+','+str(len(parts)))
    return ';'.join(parts)

def rules(root):
    return {r.findtext('SkillTypeName'):r for r in root.findall('TrainingRule')}

def spell_lists(tree):
    return {value(x)[2:-7]:[value(y) for y in x.findall('SFListItem') if visible(y)
            and 'doom_01' not in value(y,'SFIconFileName/SFString').lower()]
            for x in tree['s_Spells'].findall('SFListItem') if visible(x)}

def restore(stage,original,trainer,layout):
    client=stage/'Client/client'
    data=client/'data'
    ui=client/'ui-overrides/progression.tsv'
    runtime=stage/'Server/runtime'
    archive=dict(index(data))
    tree=nodes(ET.parse(original/TREE))
    training=rules(ET.parse(original/RULES))
    schools=spell_lists(tree)
    catalog={r[1]:r for r in (line.split('\t') for line in trainer.read_text().splitlines()) if r[0]=='magic'}
    ordered=[]
    for school,spells in schools.items():
        key='s_'+school
        ordered.extend([key,*spells])
        ordered.extend(value(y) for y in tree[key].findall('SFListItem') if value(y) in catalog)
    ordered.append('s_Teleport Anchor')
    assert set(ordered)==catalog.keys() and len(ordered)==len(catalog)
    result=[]
    for key in ordered:
        row=catalog[key]
        assert row[8]==value(tree[key],'SFIconFileName/SFString').replace('//','/')
        req=expression(training[key].find('Requirements')) if key in training else ''
        result.append('\t'.join(row+[req,'']))
    for line in ui.read_text().splitlines():
        r=line.split('\t')
        if r[1] in catalog:continue
        if r[0]=='school-passive':r[5]='s_'+r[1].split('_')[-1]
        if r[1] in ('s_Elemental Weakness','s_Physical Weakness'):
            r[0]='retired'
            r[2]=''
        result.append('\t'.join(r))
    payload=('\n'.join(result)+'\n').encode()
    ui.write_bytes(payload)
    (runtime/'seed/quests/progression.tsv').write_bytes(payload)
    for file in (TREE,RULES,LAYOUT):
        size,vol,pos,n,flags,key=row=archive['xml-files/'+file]
        assert size==n and not flags and not key
        for folder in [None,runtime/'data-overlay/xml-files',runtime/'data-view/dfdata/xml-files']:
            if folder and file==LAYOUT:continue
            root=ET.fromstring((folder/file).read_bytes() if folder else read(data,row))
            if file==RULES:
                for r in list(root.findall('TrainingRule')):
                    if r.findtext('SkillTypeName') in catalog or r.findtext('SkillTypeName')=='s_Shrapnel':root.remove(r)
                root.extend(r for k,r in training.items() if k in catalog)
            elif file==LAYOUT:
                path=".//Skill[@Name='s_Magic Skills']"
                root.find(path)[:]=list(ET.parse(layout).find(path))
            else:
                current=nodes(root)
                if not folder:
                    for branch in ['s_Spells','s_Magic Schools_Skills']:
                        current[branch][:]=list(tree[branch])
                else:
                    for school,spells in schools.items():
                        parent=current['s_'+school+'_Spells']
                        for y in list(parent.findall('SFListItem')):
                            if value(y) in catalog:parent.remove(y)
                            elif value(y) in ('s_Elemental Weakness','s_Physical Weakness'):
                                y.find('SFShowInGui/SFBool').set('Value','FALSE')
                        for name in spells:
                            if name in current:parent.append(current[name])
                    for name in catalog.keys() & current.keys():
                        for field in ('SFChildOrder','SFShowInGui','SFIconFileName','SFDisplayName'):
                            old=current[name].find(field)
                            new=tree[name].find(field)
                            if old is not None:
                                if new is None:current[name].remove(old)
                                else:old[:]=list(new)
            ET.indent(root,space='')
            raw=ET.tostring(root,encoding='utf-8',xml_declaration=True)
            if folder:(folder/file).write_bytes(raw)
            else:
                if len(raw)>size:raise ValueError((file,len(raw),size))
                with (data/f'dfdata_{vol:04d}.sfad').open('r+b') as out:
                    out.seek(pos)
                    out.write(raw.ljust(size))
                assert read(data,row)==raw.ljust(size)
    print({k:len(v) for k,v in schools.items()})

if __name__=='__main__':
    restore(*map(Path,sys.argv[1:]))
