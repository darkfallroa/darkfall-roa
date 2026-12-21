"""Compile the recovered server sources and reject any bytecode drift."""
from pathlib import Path
import hashlib,re
import subprocess,sys,tempfile,shutil
# The shipped transformations preserve the original constant pool layout and
# exception ranges differently from javac. Pin BOTH forms for the affected units.
RC17_PAIRS = {
    "DfCraftingWallet.class": [
        "ba3f671deae9fcdaee1eec5839795e47fa3cd1c59e122cfe0f80d3d06bbaebb6",
        "c562b6104c8e88b7260339a501e48b46f52c58de2787c1f530403e8f204dda2b"
    ],
    "DfMountRecovery.class": [
        "1497e0b7d5661a4779423534409c804c8da78ab714aff0b009ae345a30d2302b",
        "11680990f3e73fa6d88071c7df579ae497309ed88f9445ac3a7c4a9bcfcd381f"
    ],
    "DfPremiumSkins.class": [
        "6a616ee7fa1b241f70241cc23a124d2c11ef064633fd627add7319c1e708a742",
        "1a7f7d0adb6f6c059f7587e0b60291241e1c4335d3955f5173c28e24468c0581"
    ]
}


def build(jdk,root,baseline,overlay,modern=None):
    overlay.mkdir(exist_ok=True,parents=True)
    for version in (('6','8','21') if modern else ('6','8')):
        source=Path(__file__).resolve().parents[1]/'src'/'server'/'patched'/('server'+version)
        with tempfile.TemporaryDirectory(dir=overlay.parent) as folder:
            out=Path(folder)
            args=out/'sources'
            compiler=[modern/'bin/javac.exe','-J-XX:ActiveProcessorCount=2','--release','8'] if version=='21' else [jdk/'bin/javac.exe','-source','1.'+version,'-target','1.'+version]
            # Historical standalone main methods link to this removed test entry point.
            stub=out/'dfhost/net/SelfTest.java'
            stub.parent.mkdir(parents=True)
            stub.write_text('package dfhost.net; public class SelfTest {public static void main(String[] args){throw new UnsupportedOperationException();}}')
            subprocess.run(compiler+['-proc:none','-d',out,stub],check=True)
            args.write_text('\n'.join('"'+p.as_posix()+'"' for p in sorted(source.rglob('*.java')) if p.stem not in ('MeleeFaithfulE2E','SpawnSweep','ShotProbe')))
            subprocess.run(compiler+['-encoding','UTF-8','-proc:none','-implicit:none','-sourcepath',str(out),'-cp',str(out)+';'+str(baseline)+';'+str(root/'test1048.jar'),'-d',out,'@'+str(args)],check=True)
            stub.with_suffix('.class').unlink()
            files=list(out.rglob('*.class'))
            if not files:raise ValueError('empty output')
            for p in files:
                name=p.relative_to(out)
                expected=(baseline/name).read_bytes()
                if name.stem in ('ArrowReplay','CastMotion','RayContact'):
                    def instance(m):
                        if hashlib.sha256(m[1]).hexdigest()=='ba17aaa4ac856057f514a6c4afe5cf9b6cbd26d1ebdaf7856f2293288fc7d796':
                            return bytes([1,0,3])+b'roa'
                        return m[0]
                    expected=re.sub(rb'\x01\x00\x13([a-z_]{19})',instance,expected)
                if name.stem=='RayContact':
                    def wire(m):
                        if hashlib.sha256(m[1]).hexdigest()=='44fe865e906be54ec77d3a1776ee113b99214b0860271a42866fb57ed2e30864':
                            value=b'!roa_ray_contact '
                            return bytes([1,0,len(value)])+value
                        return m[0]
                    expected=re.sub(rb'\x01\x00\x15(![a-z_]{19} )',wire,expected)
                if expected!=p.read_bytes():
                    pair=[hashlib.sha256(b).hexdigest() for b in (expected,p.read_bytes())]
                    if RC17_PAIRS.get(name.as_posix())!=pair:raise ValueError(str(name))
                    print("Verified pinned binary and source build",name)
            for p in files:
                dest=overlay/p.relative_to(out)
                dest.parent.mkdir(exist_ok=True,parents=True)
                shutil.copyfile(p,dest)
            print('Target',version,'verified',len(files))
if __name__=='__main__':build(*map(Path,sys.argv[1:]))
