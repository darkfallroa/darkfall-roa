"""Install or verify the original grid in the required isolated loader slots."""
import argparse
from pathlib import Path
from zipfile import ZipFile

CLASSES = ('spenefett/gui/darkfall/SFWindowHotbar', 'ihr', 'ihv')

def check(client, restore=False):
    loader = (client/'com/bigpicturegames/loader/LocalUiClassLoader.class').read_bytes()
    with ZipFile(client/'client-api.jar') as jar:
        for name in CLASSES:
            path = name+'.class'
            slot = client/'ui-overrides'/path
            original = jar.read(path)
            if name.replace('/', '.').encode() not in loader or b'LocalCombatHud' in original:
                raise ValueError('Unexpected loader or jar for '+name)
            if restore and slot.read_bytes() != original:
                if b'LocalCombatHud' not in slot.read_bytes():
                    raise ValueError('Unrecognized override '+name)
                slot.write_bytes(original)
            if slot.read_bytes() != original:
                raise ValueError('Stock class mismatch '+name)
            print(name, 'matches jar')

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('client', type=Path)
    parser.add_argument('--restore', action='store_true')
    check(**vars(parser.parse_args()))
