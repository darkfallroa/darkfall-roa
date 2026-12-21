import unittest
from tools.ledger import classify

class EvidenceTests(unittest.TestCase):
    def test_gap(self):
        self.assertEqual(classify('c',[(None,'a')],[('b','c')],False),'boundary gap')
    def test_null(self):
        self.assertEqual(classify('c',[],[(None,'c')],False),'unknown origin')
    def test_timestamp(self):
        self.assertEqual(classify('a',[],[],True),'older timestamp only')
    def test_change(self):
        self.assertEqual(classify('b',[(None,'a')],[],False),'unrecorded change')
