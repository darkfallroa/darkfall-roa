"""Server adapters for skills present only in the stock client registry."""
from copy import deepcopy
from schools import ET, Path, sys, TREE, nodes, value, spell_lists

# Source, source child suffix, effect override. The server has no original definitions.
models={
    'Chant Bolt':('Sacred Missile','_HolyDam','Holy Damage'),
    'Greater Bolt':('Cursed Bolt','_1','Arcane Damage'),
    'Witch Bolt':('Cursed Bolt','_1','Bleeding Damage'),
    'Disabling Bolt':('Cursed Bolt','_1','Arcane Damage'),
    'Proc Blizzard':('Blizzard','_1',None),
    'Proc Meteor Strike':('Meteor Strike','_Impact',None),
    'Proc Unholy Flames':('Unholy Flames','_area',None)
}

def adapt(runtime,official):
    source=nodes(ET.parse(official/TREE))
    original=runtime/'data-view/dfdata/xml-files'
    changes={}
    def definition(name):
        return ET.parse(original/'server/skill'/(name.lower()+'.xml')).getroot()
    def rename(root,old,new):
        for item in root.iter('SFString'):
            if item.get('Value')==old:item.set('Value',new)
    def save(folder,doc):
        ET.indent(doc)
        (folder/'server/skill'/(value(doc,'SFSkillName/SFString').lower()+'.xml')).write_bytes(ET.tostring(doc))
    for label,(donor,suffix,effect) in models.items():
        skill='s_'+label
        old='s_'+donor
        parent=definition(old)
        client=ET.parse(official/'client/skill'/(skill+'.xml'))
        rename(parent,old,skill)
        school=next(k for k,v in spell_lists(source).items() if skill in v)
        for heir in parent.findall('SFXPHeir/SFSkillName/SFString'):
            heir.set('Value','s_'+school)
        for field in ['SFAdvancementRate','SFDelayTimerBase','SFStaminaMultiplier','SFManaCostMultiplier']:
            if client.find(field) is not None and parent.find(field) is not None:
                parent.find(field)[:]=list(client.find(field))
        for part in list(parent):
            if part.tag=='SFSubSkillName' or (part.tag=='SFConstraint' and part.find('SFResourceName') is not None):
                parent.remove(part)
        parent.extend(c for c in client.findall('SFConstraint') if c.find('SFResourceName') is not None)
        parent.extend(client.findall('SFSubSkillName'))
        changes[skill]=parent
        for ref in parent.findall('SFSubSkillName'):
            name=value(ref,'SFString')
            assert name in source
            child=definition(old+suffix)
            rename(child,old+suffix,name)
            rename(child,old,skill)
            if effect:
                disable=name=='s_Disabling Bolt_2'
                child.find('SFEffectName/SFString').set('Value','Parry Disabled' if disable else effect)
                if disable:
                    child.find('SFEffectDurationSkillFunctionName/SFString').set('Value','sf_Duration Short')
            changes[name]=child
    for folder in [runtime/'data-overlay/xml-files',original]:
        root=ET.parse(folder/TREE)
        current=nodes(root)
        ids={value(x,'SFValue/SFInteger'):key for key,x in current.items()}
        for name in changes:
            key=value(source[name],'SFValue/SFInteger')
            if ids.get(key,name)!=name:raise ValueError('Skill ID collision for '+name)
        for school,names in spell_lists(source).items():
            parent=current['s_'+school+'_Spells']
            for item in list(parent.findall('SFListItem')):
                if value(item) in names:parent.remove(item)
            for key in names:
                parent.append(deepcopy(source[key]) if key in changes else current[key])
        ET.indent(root,space='')
        root.write(folder/TREE,encoding='utf-8',xml_declaration=True)
        for doc in changes.values():save(folder,doc)
        brew=ET.parse(folder/'server/skill/s_witches brew.xml').getroot()
        for heir in brew.findall('SFXPHeir/SFSkillName/SFString'):
            if heir.get('Value')=='s_Lesser Magic':heir.set('Value','s_Witchcraft')
        save(folder,brew)
if __name__=='__main__':
    adapt(*map(Path,sys.argv[1:]))
