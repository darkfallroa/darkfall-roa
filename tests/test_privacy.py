import io
import os
import sqlite3
import unittest
import zipfile
from tools import privacy_check as guard

class PrivacyTests(unittest.TestCase):
    def setUp(self):
        guard.issues.clear()

    def test_nested_zip_and_utf16(self):
        blob='.'.join(map(str,[192,0,2,15])).encode('utf-16-le')
        for i in range(2):
            data=io.BytesIO()
            with zipfile.ZipFile(data,'w',compression=zipfile.ZIP_DEFLATED) as z:
                z.writestr('asset',blob)
            blob=data.getvalue()
        guard.inspect('fixture',io.BytesIO(blob))
        self.assertIn(('fixture#0#0','address'),guard.issues)

    def test_sqlite(self):
        with sqlite3.connect(':memory:') as db:
            db.execute('create table sample(value text)')
            db.execute('insert into sample values (?)',('a'+'@'+'example.org',))
            guard.inspect('fixture',io.BytesIO(db.serialize()))
        self.assertIn(('fixture','database'),guard.issues)
        self.assertIn(('fixture','mail'),guard.issues)

    def test_private_markers(self):
        for category,text in [('credential','gh'+'p_'+'z'*25),('local path','Q:'+chr(92)+'Users'+chr(92)),('key','-----'+'BEGIN PRIVATE KEY-----'),('webhook','/api/'+'webhooks/'),('host','sample'+'.lan')]:
            guard.scan('sample',text.encode('utf-16-be'))
            self.assertIn(('sample',category),guard.issues)

    def test_message_does_not_leak_values(self):
        value=os.getenv('COMPUTERNAME')
        if value:
            guard.scan('fixture',value.encode('utf-16-le'))
            self.assertIn(('fixture','COMPUTERNAME'),guard.issues)
            self.assertNotIn(value,repr(guard.issues))

    def test_unreadable_archive_is_not_clean(self):
        with self.assertRaises(zipfile.BadZipFile):
            guard.inspect('fixture',io.BytesIO(b'PK'+bytes(30)))
