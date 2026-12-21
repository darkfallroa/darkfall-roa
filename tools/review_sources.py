"""Check review-only reconstructions without putting them on the runtime classpath."""
from pathlib import Path
import subprocess
import sys

jdk = Path(sys.argv[1]) / "bin"
base = Path("local/dev/cutoff")
out = Path("local/review")
out.mkdir(exist_ok=True, parents=True)
sources = sorted(Path("src/server/patched/recovered").rglob("*.java"))
subprocess.run([jdk/"javac.exe", "-proc:none", "-implicit:none", "-encoding", "UTF-8",
                "-cp", str(base)+";local/dev/test1048.jar", "-d", out, *sources], check=True)


def read(folder, names, code):
    args = [jdk/"javap.exe", "-p", "-s", "-classpath", folder]
    if code:
        args.append("-c")
    return subprocess.check_output([*args, *names])


names = [".".join(p.relative_to(out).with_suffix("").parts) for p in sorted(out.rglob("*.class"))]
if len(names) != 8 or read(out, names, False) != read(base, names, False):
    raise SystemExit("Review class signatures differ")
nested = [name for name in names if "$" in name]
if len(nested) != 6 or read(out, nested, True) != read(base, nested, True):
    raise SystemExit("Review nested instructions differ")
print("Review only: eight matching signatures and six matching nested disassemblies")
