import unittest
from pathlib import Path


class WorldOptions(unittest.TestCase):
    def test_profile(self):
        code = (Path(__file__).resolve().parents[1] / "src/launcher/World.cs").read_text()
        compact = "".join(code.split())
        self.assertNotIn('Set("ubelenfau.openUnclaimed","true")',compact)
        expected = {
            "df64instance": '"roa"', "createTimeoutMs": "0", "chatcmd": '"true"',
            "ubelenfau": '"false"',
            "ingress.denyFile": "deny", "ingress.allowFile": "allow",
            "worldEdit.dungeonGeometry": 'At("dungeon-geometry")',
            "mapshare.file": 'At("state/map_sharing.properties")',
            "ext.file": 'At("state/skill_extensions.properties")',
            "cityRights.file": 'At("state/clan_build_ranks.properties")',
        }
        for key, value in expected.items():
            with self.subTest(key=key):
                self.assertIn(f'Set("{key}",{value})', compact)
        self.assertIn('mode=enforce', compact)
