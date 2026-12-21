import unittest
from pathlib import Path

class Flags(unittest.TestCase):
    def test_required(self):
        source=(Path(__file__).resolve().parents[1]/"src/launcher/World.cs").read_text()
        for key,value in {'combat.noSpellSurge': 'true', 'combat.jumpWhileCasting': 'false', 'melee.shortPvpReach': 'true', 'ai.casterRelease': 'true', 'ai.groundMobStability': 'true', 'ai.meleeRecoveryBrake': 'true', 'ai.patrolIdleRecovery': 'true', 'collisionOverlay': 'off', 'navmeshOverlay': 'off', 'ocean': 'normal', 'gank.seconds': '300', 'gank.releaseSeconds': '3', 'gankTimers.releaseSeconds': '3', 'gankTimers.clientClock': 'true', 'handshake.noPingInAuth': 'true', 'movementClock.normalizeReceiverStep': 'true'}.items():
            self.assertIn(f'Set("{key}", "{value}")',source)
        self.assertIn('Set("worldClock.file"',source)
