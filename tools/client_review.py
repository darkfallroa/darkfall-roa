"""Compile client reconstructions in isolation. Never publish them as overrides."""
import subprocess
import sys
from pathlib import Path

jdk, client = map(Path, sys.argv[1:])
ui = client / "ui-overrides"
out = Path("local/client-review")
out.mkdir(parents=True, exist_ok=True)
sources = sorted(Path("src/client/patched/client-review").glob("*.java"))
groups = {}
for source in sources:
    version = (ui / (source.stem + ".class")).read_bytes()[7]
    groups.setdefault(version, []).append(source)
for version, files in groups.items():
    options = ["--release", "8"] if version == 52 else []
    subprocess.run([jdk/"bin/javac.exe", "-J-XX:ActiveProcessorCount=2", "-encoding", "UTF-8",
                    "-proc:none", "-implicit:none", "-cp", str(ui)+";"+str(client)+";local/dev/client-api.jar",
                    "-d", out, *options, *files], check=True)

def dump(cp, name, code):
    args = [jdk/"bin/javap.exe", "-classpath", cp, "-p", "-s"]
    if code:
        args.append("-c")
    return subprocess.check_output([*args, name]).splitlines()[1:]

for f in sorted(out.glob("*.class")):
    if dump(ui, f.stem, False) != dump(out, f.stem, False):
        raise ValueError("Signature mismatch "+f.stem)
    print(f.stem, "signature match, disassembly", "equal" if dump(ui, f.stem, True)==dump(out, f.stem, True) else "different")
