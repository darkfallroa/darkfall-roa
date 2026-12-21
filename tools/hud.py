"""Apply UI changes to a staged client, requiring exact input classes."""
from pathlib import Path
import hashlib,sys

def patch(data,expected):
    if hashlib.sha256(data).hexdigest()!=expected:raise ValueError('Unexpected class version')
def once(data,before,after):
    if data.count(before)!=1 or len(before)!=len(after):raise ValueError('Unexpected instruction')
    return data.replace(before,after)
def apply(client):
    path=client/'ui-overrides/LocalUiPersistence.class'
    data=path.read_bytes()
    patch(data,'a81f46afec86dc9b75d5f477237969852e7a355e5559365acfcd53fd84380dfa')
    data=once(data,b'LocalCombatHud',b'LocalChatStyle')
    # Suppress calls to custom item, loot, map, wallet and menu updates.
    for ref in [465,470,473,476,479,482,485,488,491,494]:
        data=once(data,b'\x2a\xb8'+ref.to_bytes(2,'big'),bytes(4))
    path.write_bytes(data)
if __name__=='__main__':apply(Path(sys.argv[1]))
