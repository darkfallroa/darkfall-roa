import unittest
from tools import privacy_check

class SkinLabel(unittest.TestCase):
    def test_obsolete_comment(self):
        old = "Darkfall " + "example" + " native item skin selections"
        for encoding in ("ascii","utf-16-le","utf-16-be"):
            label = "fixture-" + encoding
            issue = (label,"obsolete skin comment")
            try:
                privacy_check.scan(label,"Darkfall Roa item skin selections".encode(encoding))
                self.assertNotIn(issue,privacy_check.issues)
                privacy_check.scan(label,old.encode(encoding))
                self.assertIn(issue,privacy_check.issues)
            finally:
                privacy_check.issues.discard(issue)
