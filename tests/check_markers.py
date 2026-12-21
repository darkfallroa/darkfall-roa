"""Validate the clean-world simulator evidence for both peers and all delays."""
from pathlib import Path
import sys
def check(root):
    for delay in ('0','300','600'):
        folder=root/delay
        lines=(folder/'school-proof.txt').read_text().splitlines()
        for resource,old,count in [(103389,44544,82),(103448,44576,4)]:
            prefix=f'1652 resource {resource} old class {old} bytes '
            if sum(x.startswith(prefix) for x in lines)!=count:raise ValueError('Marker count or legacy offset')
        if sum(x.startswith('1652 ') for x in lines)!=86:raise ValueError('Marker layout')
        for outcome in ('Bluetail object received','Spells with mana cost 10','Matching impacts 10'):
            if outcome not in lines:raise ValueError(outcome)
        own={peer:int((folder/f'self-{peer}.txt').read_text()) for peer in 'ab'}
        if set(own.values())!={50000,50001}:raise ValueError('Character identity')
        for peer,expected in [('a',f"[{own['b']}]"),('b',f"[{own['a']}]")]:
            if (folder/f'peer-{peer}.txt').read_text().strip()!=expected:raise ValueError('Peer replication')
        print(delay,'ms verified')
if __name__=='__main__':check(Path(sys.argv[1]))
