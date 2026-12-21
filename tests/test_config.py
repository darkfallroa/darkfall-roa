import unittest,sys,os,subprocess,tempfile
from pathlib import Path
from xml.etree import ElementTree as ET

@unittest.skipUnless(os.environ.get("ROA_CONFIG_CLIENT"),"requires installed client")
class ClientConfig(unittest.TestCase):
    def test_render(self):
        root=Path(os.environ["ROA_CONFIG_CLIENT"]).resolve()
        exe=root/"Darkfall Roa.exe"
        def check(folder):
            return subprocess.run([exe,"--config-test",folder],creationflags=subprocess.CREATE_NO_WINDOW).returncode
        self.assertEqual(check(root),0)
        rendered=root/"client/temp/runtime.xml"
        tree=ET.parse(rendered)
        self.assertNotIn("CLIENT_ROOT",ET.tostring(tree.getroot(),encoding="unicode"))
        from tools.assets import index
        client=root/"client"
        self.assertTrue((client/tree.find("BasePath").get("Value")).is_dir())
        filename=tree.find(".//JavaConfigurationFile").get("Value")
        self.assertIn("xml-files/config/"+filename,{key for key,_ in index(client/"data")})
        for node in tree.iter():
            for attr,value in node.attrib.items():
                if attr in ("Filename","ArchiveName") or str(root) in value:
                    path=Path(value.split("=",1)[-1] if value.startswith("-D") else value)
                    if attr=="Filename":path=path.parent
                    if attr=="ArchiveName":path=path.with_suffix(".sfai")
                    self.assertTrue(path.is_absolute() and path.exists(),attr)
        with tempfile.TemporaryDirectory() as tmp:
            tmp=Path(tmp)
            for key in ["client/darkfall.exe","client/filekeys.xml","jre/bin/server/jvm.dll","client/data/dfdata.sfai"]+["client/data/dfdata_%04d.sfad"%i for i in range(307)]:
                file=tmp/key
                file.parent.mkdir(exist_ok=True,parents=True)
                file.write_bytes(b"x")
            (tmp/"client/ui-overrides").mkdir()
            template=tmp/"client/client-template.xml"
            template.write_bytes((root/"client/client-template.xml").read_bytes())
            self.assertEqual(check(tmp),0)
            file.unlink()
            self.assertNotEqual(check(tmp),0)
            file.write_bytes(b"x")
            tree=ET.parse(template)
            ET.SubElement(tree.getroot(),"Unresolved").text="CLIENT_ROOT"
            tree.write(template,encoding="utf-8")
            self.assertNotEqual(check(tmp),0)
