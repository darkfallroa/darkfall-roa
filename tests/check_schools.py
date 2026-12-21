from pathlib import Path
import sys
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'tools'))
from schools import *
def check(client,server,original=None):
    data=client/'client/data'
    archive=dict(index(data))
    def asset(path):return ET.fromstring(read(data,archive['xml-files/'+path]))
    native=nodes(asset(TREE))
    source=nodes(ET.parse(original/TREE)) if original else native
    for key in ['s_Spells','s_Magic Schools_Skills']:
        if original:
            def registry(node):
                return [(e.tag,sorted(e.attrib.items())) for e in node.iter()]
            assert registry(native[key])==registry(source[key]),key
    training=rules(ET.parse(original/RULES)) if original else rules(asset(RULES))
    runtime=server/'runtime'
    payload=(client/'client/ui-overrides/progression.tsv').read_bytes()
    assert payload==(runtime/'seed/quests/progression.tsv').read_bytes()
    rows=[row.split('\t') for row in payload.decode().splitlines()]
    by_name={r[1]:r for r in rows}
    assert len(by_name)==len(rows)
    schools=spell_lists(source)
    assert len(schools)==10
    assert schools==spell_lists(native)
    assert [s.get('Name')[2:] for s in asset(LAYOUT).find(".//Skill[@Name='s_Magic Skills']")]==list(schools)
    runtime_dirs=[runtime/'data-overlay/xml-files',runtime/'data-view/dfdata/xml-files']
    trees=[nodes(ET.parse(d/TREE)) for d in runtime_dirs]
    # Check both names and IDs including hidden children. A later dict entry can mask duplicate IDs.
    for root in [asset(TREE)] + [ET.parse(d/TREE) for d in runtime_dirs]:
        pairs = [(value(n), value(n,'SFValue/SFInteger')) for n in root.iter('SFListItem')]
        for key in ('s_Impulse','s_Impulse_1','s_Disabling Bolt','s_Disabling Bolt_1',
                    's_Disabling Bolt_2','s_Disabling Shot'):
            ident = value(source[key],'SFValue/SFInteger')
            assert [(k,i) for k,i in pairs if k==key or i==ident]==[(key,ident)],key
        assert not any(k in ('s_Shrapnel','s_Shrapnel_1') for k,i in pairs)
    training_sets=[rules(ET.parse(d/RULES)) for d in runtime_dirs]+[rules(asset(RULES))]
    for group in training_sets:
        assert 's_Shrapnel' not in group and 's_Impulse' in group
    missing=[]
    for r in rows:
        assert r[2] not in ('Core Magic','Elemental Magic','Witchcraft & Necromancy','Core Magic Schools')
        if r[0]=='alias':assert r[5][2:] not in schools
    for school,expected in schools.items():
        skill='s_'+school
        actual=[r[1] for r in rows if r[2]==school and r[0]=='magic' and r[1]!=skill and '_' not in r[1][2:]]
        assert actual==expected,(school,actual,expected)
        assert by_name[skill][0]=='magic'
        for key in [skill]+expected:
            row=by_name[key]
            assert row[8]==value(source[key],'SFIconFileName/SFString').replace('//','/')
            assert 'xml-files/client/skill/'+key.lower()+'.xml' in archive,key
            rule=expression(training[key].find('Requirements')) if key in training else ''
            assert row[10]==rule,key
            for group in training_sets:
                assert (expression(group[key].find('Requirements')) if key in group else '')==rule,key
            for tree,folder in zip(trees,runtime_dirs):
                if folder==runtime_dirs[1]:
                    path=folder/'server/skill'/(key.lower()+'.xml')
                    assert path.exists(),key
                    skill_data=ET.parse(path)
                    for heir in skill_data.findall('SFXPHeir/SFSkillName/SFString'):
                        if heir.get('Value')[2:] in schools:assert heir.get('Value')==skill,key
                    for child in skill_data.findall('SFSubSkillName/SFString'):
                        assert (path.parent/(child.get('Value').lower()+'.xml')).exists(),key
                if key in tree:
                    assert value(tree[key],'SFValue/SFInteger')==value(source[key],'SFValue/SFInteger')
                elif key not in missing:missing.append(key)
        print(school,len(expected),len(actual),'catalog difference',set(expected)^set(actual))
    print('Server registry gaps',missing)
    if missing:raise ValueError('Server coverage incomplete')
if __name__=='__main__':
    check(*(Path(s) for s in sys.argv[1:]))
