"""Compile explicit units against an installed game. Run via the PowerShell wrappers."""
from pathlib import Path
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import tempfile
import zipfile

operation, side, directory, *requested = sys.argv[1:]
install = Path(directory).resolve(strict=True)
repo = Path(__file__).resolve().parents[2]
os.chdir(repo)
client = side == 'client'
base = install / ('client' if client else 'runtime')
jar = base / ('client-api.jar' if client else 'test1048.jar')
roots = ['ui-overrides', '.'] if client else ['overlay', 'server-classes']
classpath = os.pathsep.join(map(str, [*(base / r for r in roots), jar]))
work = repo / 'local/dev-java' / side / hashlib.sha256(str(install).encode()).hexdigest()[:16]
work.mkdir(parents=True, exist_ok=True)
stage = work / 'stage'
manifest = install / 'files.json'
loader = Path('com/bigpicturegames/loader/LocalUiClassLoader.class')


def require(ok, message):
    if not ok:
        raise SystemExit(message)


def tool(name):
    home = os.environ.get('JAVA21_HOME' if client else 'JAVA8_HOME')
    return str(Path(home)/'bin'/name) if home else name


def unit(path):
    package = re.search(r'(?m)^\s*package\s+([\w.]+)\s*;', path.read_text('utf-8-sig'))
    return (package[1] + '.' if package else '') + path.stem


def select():
    root = Path('src', side)
    if requested == ['all-changed']:
        names = []
        for args in [['diff','HEAD','--name-only','--diff-filter=ACMR'], ['ls-files','--others','--exclude-standard']]:
            names.extend(subprocess.check_output(['git',*args,'-z','--',root]).decode().split('\0'))
        return sorted({Path(n) for n in names if n.endswith('.java')})
    selected = set()
    for arg in requested:
        for name in arg.split(','):
            p = Path(name)
            if p.is_file() and p.suffix == '.java':
                p = p.resolve().relative_to(repo)
                require(p.is_relative_to(root), 'Wrong source tree')
                selected.add(p)
                continue
            require(re.fullmatch(r'[\w.$]+',name), 'Expected a binary name or existing source path')
            for folder in ('patched','stock'):
                choices = [p for p in (root/folder).rglob(name.split('.')[-1]+'.java')
                           if unit(p) == name or p.stem == name]
                if choices:
                    if len(choices)>1 and not client:
                        active = [p for p in choices if p.parts[3]=='overlay']
                        choices = active or choices
                    require(len(choices)==1, f'Ambiguous {name}, pass a source path')
                    selected.add(choices[0])
                    break
            else:
                if '$' in name:
                    outer = name.split('$')[0]
                    found = [p for p in root.rglob(outer.split('.')[-1]+'.java') if unit(p)==outer]
                    if found:
                        selected.add(sorted(found)[0])
                        continue
                raise SystemExit('Unknown source '+name)
    return sorted(selected)


def target(name, archive):
    path = Path(name.replace('.','/')+'.class')
    for folder in roots[:1] if client else roots:
        candidate = base/folder/path
        if candidate.is_file():
            return folder, candidate.read_bytes()[7]
    if not client and path.as_posix() in archive.namelist():
        return roots[0], archive.open(path.as_posix()).read(8)[7]
    return roots[0], 65 if client else 52


def build(tmp):
    paths = select()
    require(paths, 'No Java edits')
    groups = {}
    seen = set()
    with zipfile.ZipFile(jar) as archive:
        for path in paths:
            name = unit(path)
            require(name not in seen, 'Select one source for '+name)
            seen.add(name)
            folder, major = target(name, archive)
            if not client and path.parts[2:4] == ('patched','classes'):
                folder = 'server-classes'
                major = (base/folder/(name.replace('.','/')+'.class')).read_bytes()[7] if (base/folder/(name.replace('.','/')+'.class')).exists() else 52
            groups.setdefault((65 if client else major,folder), {})[name] = (folder,path)
    empty = tmp/'empty'
    empty.mkdir()
    output = tmp/'stage'
    additions = []
    for (major,folder), entries in groups.items():
        out = tmp/str(major)/folder
        out.mkdir(parents=True)
        release = str(major-44)
        opts = ['--release','21'] if client else ['-source',release,'-target',release]
        subprocess.run([tool('javac'),*opts,'-encoding','UTF-8','-proc:none','-implicit:none',
                        '-sourcepath',empty,'-classpath',classpath,'-d',out,
                        *(p for _,p in entries.values())],check=True)
        for file in out.rglob('*.class'):
            rel = file.relative_to(out)
            name = '.'.join(rel.with_suffix('').parts)
            owner = name if name in entries else name.split('$')[0]
            folder = entries.get(owner, next(iter(entries.values())))[0]
            require(file.read_bytes()[7]==major,'Unexpected compiler version')
            dest = output/folder/rel
            require(not dest.exists(),'Duplicate '+name)
            dest.parent.mkdir(parents=True,exist_ok=True)
            shutil.copyfile(file,dest)
            if client:
                additions.append(name)
    if client:
        dest = output/loader
        dest.parent.mkdir(parents=True,exist_ok=True)
        subprocess.run([tool('java'),'--add-exports=java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED',
                        'tools/dev/ExtendLoader.java',base/loader,dest,*additions],check=True)
    require(output.exists(),'No classes emitted')
    output.rename(stage)
    print(len(list(stage.rglob('*.class'))),'class files staged in',stage)


def checked(rel):
    path = install/rel
    require(path.resolve().is_relative_to(install) and
            (path == manifest or (path.is_relative_to(base) and path.suffix=='.class')),
            'Invalid backup path')
    return path


def restore(backup):
    for rel in json.loads((backup/'index.json').read_text()):
        dest = checked(rel)
        if (backup/rel).exists():
            shutil.copyfile(backup/rel,dest)
        else:
            dest.unlink(missing_ok=True)
    (backup/'index.json').rename(backup/'restored.json')


def deploy():
    files = { (base/f.relative_to(stage)).relative_to(install).as_posix():f
              for f in stage.rglob('*.class') }
    require(files,'Build first')
    hashes = json.loads(manifest.read_text('utf-8-sig'))
    backup = Path(tempfile.mkdtemp(dir=work,prefix='backup-'))
    for rel in [*files,'files.json']:
        old = checked(rel)
        if old.exists():
            (backup/rel).parent.mkdir(parents=True,exist_ok=True)
            shutil.copyfile(old,backup/rel)
    (backup/'index.json').write_text(json.dumps([*files,'files.json']))
    try:
        for rel,file in files.items():
            dest = checked(rel)
            dest.parent.mkdir(parents=True,exist_ok=True)
            shutil.copyfile(file,dest)
            hashes[rel] = hashlib.sha256(file.read_bytes()).hexdigest().upper()
        manifest.write_text(json.dumps(hashes),encoding='utf-8')
    except BaseException:
        restore(backup)
        raise
    print('Installed',len(files),'files. Backup',backup)


require(jar.is_file() and manifest.is_file(),'Select the installed application root')
if operation=='build':
    if stage.exists():
        require(stage.resolve().parent == work and not stage.is_symlink(), 'Invalid stage')
        shutil.rmtree(stage)
    with tempfile.TemporaryDirectory(dir=work) as temp:
        build(Path(temp))
else:
    require((install/'.dev-install').is_file(),'Create .dev-install in a disposable copy first')
    if operation=='rollback':
        indexes = list(work.glob('backup-*/index.json'))
        require(indexes,'Nothing to roll back')
        restore(max(indexes,key=lambda p:p.stat().st_mtime_ns).parent)
    elif operation=='install':
        deploy()
