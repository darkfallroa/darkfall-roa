import hashlib
import json
import os
from pathlib import Path
import subprocess
import tempfile
import unittest


@unittest.skipUnless(os.getenv("ROA_SETUP"), "requires setup")
class Maintenance(unittest.TestCase):
    def test_server_data_choices(self):
        for keep in (True, False):
            with self.subTest(keep=keep), tempfile.TemporaryDirectory() as temp:
                root=Path(temp)/"Server folder"
                shipped=["server.mode","runtime/test1048.jar"]
                transient=["runtime/logs/game.log","runtime/run/config/session","runtime/simulator.db"]
                world="runtime/state/dbgate/sql/world.tsv"
                for item in shipped+transient+[world]:
                    target=root/item
                    target.parent.mkdir(parents=True,exist_ok=True)
                    target.write_bytes(b"sample")
                manifest={key:hashlib.sha256(b"sample").hexdigest().upper() for key in shipped}
                (root/"files.json").write_text(json.dumps(manifest))
                command=[os.environ["ROA_SETUP"],"--uninstall-test",root]
                if keep:
                    command.append("--keep")
                subprocess.run(command,check=True,creationflags=subprocess.CREATE_NO_WINDOW)
                self.assertEqual({p.relative_to(root).as_posix() for p in root.rglob("*") if p.is_file()},
                                 {world} if keep else set())
