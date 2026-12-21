// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import spenefett.util.SFVector3;

public class egs {
    private jtz flx = new jtz(hip.igT + "xml-files/objectspace/" + "terr" + "/");
    private int fly = 32;
    hom[] flz;

    public void aCB() {
        this.aCD();
    }

    public hom[] aCC() {
        Object object;
        boolean bl2;
        hom[] homArray = null;
        if (!this.flx.exists() && !(bl2 = this.flx.mkdir())) {
            object = "Destination Dir [" + this.flx + "] does not exist!";
            assert (false) : object;
            System.out.println("Error: createTerrainXMLFiles() : " + (String)object);
        }
        String string = null;
        object = null;
        ArrayList arrayList = kvs.cgy();
        String[] stringArray = hip.ilr;
        String[] stringArray2 = hip.ils;
        int n2 = 100;
        for (int i2 = 0; i2 < this.fly; ++i2) {
            for (int i3 = 0; i3 < this.fly; ++i3) {
                string = stringArray[i3] + stringArray2[i2];
                string = string.toLowerCase();
                object = hip.lI(string);
                ((SFVector3)object).x += 512.0f;
                ((SFVector3)object).z += 512.0f;
                string = string + ".xml";
                hom hom2 = new hom();
                hom2.setName(string);
                hom2.setPosition((SFVector3)object);
                hom2.zU(n2);
                arrayList.add(hom2);
                ++n2;
            }
        }
        homArray = arrayList.toArray(new hom[arrayList.size()]);
        return homArray;
    }

    private void aCD() {
        String string;
        int n2;
        boolean bl2;
        this.flx = new jtz(hip.igT + "xml-files/objectspace/" + "border_tiles" + "/");
        if (!this.flx.exists() && !(bl2 = this.flx.mkdir())) {
            String string2 = "Destination Dir [" + this.flx + "] does not exist!";
            assert (false) : string2;
            System.out.println("Error: createTerrainXMLFiles() : " + string2);
        }
        ArrayList arrayList = kvs.cgy();
        int n3 = 1124;
        String string3 = null;
        string3 = "a01";
        SFVector3 sFVector3 = hip.lI(string3);
        sFVector3.x -= 512.0f;
        sFVector3.z += 1536.0f;
        hom hom2 = new hom();
        hom2.setName("end_of_world_tile_nw_01.xml");
        hom2.md(hom2.getName());
        hom2.setPosition(sFVector3);
        hom2.zU(n3);
        arrayList.add(hom2);
        ++n3;
        string3 = "ff01";
        sFVector3 = hip.lI(string3);
        sFVector3.x += 1536.0f;
        sFVector3.z += 1536.0f;
        hom2 = new hom();
        hom2.setName("end_of_world_tile_ne_01.xml");
        hom2.md(hom2.getName());
        hom2.setPosition(sFVector3);
        hom2.zU(n3);
        arrayList.add(hom2);
        ++n3;
        string3 = "ff32";
        sFVector3 = hip.lI(string3);
        sFVector3.x += 1536.0f;
        sFVector3.z -= 512.0f;
        hom2 = new hom();
        hom2.setName("end_of_world_tile_se_01.xml");
        hom2.md(hom2.getName());
        hom2.setPosition(sFVector3);
        hom2.zU(n3);
        arrayList.add(hom2);
        ++n3;
        string3 = "a32";
        sFVector3 = hip.lI(string3);
        sFVector3.x -= 512.0f;
        sFVector3.z -= 512.0f;
        hom2 = new hom();
        hom2.setName("end_of_world_tile_sw_01.xml");
        hom2.md(hom2.getName());
        hom2.setPosition(sFVector3);
        hom2.zU(n3);
        arrayList.add(hom2);
        ++n3;
        string3 = "a01";
        sFVector3 = hip.lI(string3);
        sFVector3.z += 1536.0f;
        sFVector3.x += 512.0f;
        int n4 = 32;
        for (n2 = 1; n2 <= n4; ++n2) {
            string = Integer.toString(n2);
            if (n2 < 10) {
                string = "0" + n2;
            }
            hom2 = new hom();
            hom2.setName("end_of_world_tile_n_" + string);
            hom2.setPosition(sFVector3);
            hom2.zU(n3);
            hom2.md("end_of_world_tile_n_01.xml");
            arrayList.add(hom2);
            ++n3;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.x += 1024.0f;
        }
        string3 = "a32";
        sFVector3 = hip.lI(string3);
        sFVector3.z -= 512.0f;
        sFVector3.x += 512.0f;
        n4 = 32;
        for (n2 = 1; n2 <= n4; ++n2) {
            string = Integer.toString(n2);
            if (n2 < 10) {
                string = "0" + n2;
            }
            hom2 = new hom();
            hom2.setName("end_of_world_tile_s_" + string);
            hom2.setPosition(sFVector3);
            hom2.zU(n3);
            hom2.md("end_of_world_tile_s_01.xml");
            arrayList.add(hom2);
            ++n3;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.x += 1024.0f;
        }
        string3 = "ff01";
        sFVector3 = hip.lI(string3);
        sFVector3.z += 512.0f;
        sFVector3.x += 1536.0f;
        n4 = 32;
        for (n2 = 1; n2 <= n4; ++n2) {
            string = Integer.toString(n2);
            if (n2 < 10) {
                string = "0" + n2;
            }
            hom2 = new hom();
            hom2.setName("end_of_world_tile_e_" + string);
            hom2.setPosition(sFVector3);
            hom2.zU(n3);
            hom2.md("end_of_world_tile_e_01.xml");
            arrayList.add(hom2);
            ++n3;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.z -= 1024.0f;
        }
        string3 = "a01";
        sFVector3 = hip.lI(string3);
        sFVector3.z += 512.0f;
        sFVector3.x -= 512.0f;
        n4 = 32;
        for (n2 = 1; n2 <= n4; ++n2) {
            string = Integer.toString(n2);
            if (n2 < 10) {
                string = "0" + n2;
            }
            hom2 = new hom();
            hom2.setName("end_of_world_tile_w_" + string);
            hom2.setPosition(sFVector3);
            hom2.zU(n3);
            hom2.md("end_of_world_tile_w_01.xml");
            arrayList.add(hom2);
            ++n3;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.z -= 1024.0f;
        }
        this.a(arrayList.toArray(new hom[arrayList.size()]), true);
    }

    private void a(hom[] homArray) {
        this.a(homArray, false);
    }

    private void a(hom[] homArray, boolean bl2) {
        for (int i2 = 0; i2 < homArray.length; ++i2) {
            Object object;
            hom hom2 = homArray[i2];
            dkh.c(0, this.getClass().getName(), "writeTerrainFiles() : Name is =" + hom2.getName());
            jtz jtz2 = null;
            jtz2 = new jtz(this.flx + "/" + hom2.getName());
            if (bl2) {
                boolean bl3;
                object = new jtz(this.flx + "/" + kqo.qR(hom2.getName()));
                if (!((File)object).exists() && !(bl3 = ((File)object).mkdir())) {
                    dkh.c(0, this.getClass().getSimpleName(), "writeGenericSeaTerrainFiles() : Could not create dir ->" + object);
                }
                jtz2 = new jtz(((File)object).getAbsolutePath() + "/" + hom2.getName());
            }
            object = null;
            object = hom2.btI() == null ? this.a("terrain_" + hom2.getName(), hom2.getPosition(), hom2.btH()) : this.a(hom2.btI(), hom2.getPosition(), hom2.btH());
            Document document = jqv.pM((String)object);
            gbw.b(document, jtz2);
        }
    }

    private void a(hom[] homArray, List list) {
        int n2 = 100;
        for (int i2 = 0; i2 < homArray.length; ++i2) {
            boolean bl2;
            hom hom2 = homArray[i2];
            if (!list.contains(hom2.getName())) continue;
            dkh.c(0, this.getClass().getName(), "writeTerrainFiles() : Name is =" + hom2.getName());
            jtz jtz2 = new jtz(this.flx + "/" + kqo.qR(hom2.getName()));
            if (!jtz2.exists() && !(bl2 = jtz2.mkdir())) {
                dkh.c(0, this.getClass().getSimpleName(), "writeGenericSeaTerrainFiles() : Could not create dir ->" + jtz2);
            }
            jtz jtz3 = new jtz(jtz2.getAbsolutePath() + "/" + hom2.getName());
            String string = this.a(jtz3, hom2.getPosition(), n2);
            Document document = jqv.pM(string);
            gbw.b(document, jtz3);
        }
    }

    public int hX(String string) {
        string = string + ".xml";
        if (this.flz == null) {
            this.flz = this.aCC();
        }
        for (hom hom2 : this.flz) {
            if (!hom2.getName().equals(string)) continue;
            return hom2.btH();
        }
        assert (false);
        return -1;
    }

    private String a(String string, SFVector3 sFVector3, int n2) {
        String string2 = "";
        string2 = string2 + "<SFObjectSpace>\n";
        string2 = string2 + "<ObjectSpaceGuid>\n";
        string2 = string2 + "<SFInteger Value=\"" + Integer.toString(n2) + "\"/>\n";
        string2 = string2 + "</ObjectSpaceGuid>\n";
        string2 = string2 + "<VersionInformation Major=\"0\" Minor=\"1\"/>\n";
        string2 = string2 + "<ObjectSpaceName>\n";
        string2 = string2 + "<SFString Value=\"" + string + "\"/>\n";
        string2 = string2 + "</ObjectSpaceName>\n";
        string2 = string2 + "<ObjectSpaceType>\n";
        string2 = string2 + "<SFInteger Value=\"1\"/>\n";
        string2 = string2 + "</ObjectSpaceType>\n";
        string2 = string2 + "<SFWorldMeshObject>\n";
        string2 = string2 + "<Guid>\n";
        string2 = string2 + "<SFInteger Value=\"1\"/>\n";
        string2 = string2 + "</Guid>\n";
        string2 = string2 + "    <ResourceType>\n";
        string2 = string2 + "        <SFInteger Value=\"24\"/>\n";
        string2 = string2 + "    </ResourceType>\n";
        string2 = string2 + "<Position>\n";
        string2 = string2 + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        string2 = string2 + "</Position>\n";
        string2 = string2 + "<Rotation>\n";
        string2 = string2 + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        string2 = string2 + "</Rotation>\n";
        string2 = string2 + "<Scale>\n";
        string2 = string2 + "<SFFloat Value=\"1.0\"/>\n";
        string2 = string2 + "</Scale>\n";
        string2 = string2 + "<DescriptionFilename>\n";
        string2 = string2 + "<SFString Value=\"" + "terrain/" + string + "\"/>\n";
        string2 = string2 + "</DescriptionFilename>\n";
        string2 = string2 + "</SFWorldMeshObject>\n";
        string2 = string2 + "</SFObjectSpace>\n";
        return string2;
    }

    private String a(jtz jtz2, SFVector3 sFVector3, int n2) {
        String string = "";
        String string2 = jtz2.getName().substring(0, jtz2.getName().lastIndexOf("."));
        string = string + "<SFObjectSpace>\n";
        string = string + "<ObjectSpaceGuid>\n";
        string = string + "<SFInteger Value=\"" + Integer.toString(n2) + "\"/>\n";
        string = string + "</ObjectSpaceGuid>\n";
        string = string + "<VersionInformation Major=\"0\" Minor=\"1\"/>\n";
        string = string + "<ObjectSpaceName>\n";
        string = string + "<SFString Value=\"" + string2 + "(SEA)\"/>\n";
        string = string + "</ObjectSpaceName>\n";
        string = string + "<ObjectSpaceType>\n";
        string = string + "<SFInteger Value=\"1\"/>\n";
        string = string + "</ObjectSpaceType>\n";
        string = string + "<SFWorldMeshObject>\n";
        string = string + "<Guid>\n";
        string = string + "<SFInteger Value=\"1\"/>\n";
        string = string + "</Guid>\n";
        string = string + "    <ResourceType>\n";
        string = string + "        <SFInteger Value=\"24\"/>\n";
        string = string + "    </ResourceType>\n";
        string = string + "<Position>\n";
        string = string + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        string = string + "</Position>\n";
        string = string + "<Rotation>\n";
        string = string + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        string = string + "</Rotation>\n";
        string = string + "<Scale>\n";
        string = string + "<SFFloat Value=\"1.0\"/>\n";
        string = string + "</Scale>\n";
        string = string + "<DescriptionFilename>\n";
        string = string + "<SFString Value=\"" + "terrain\\underwater_tile_01.xml\"/>\n";
        string = string + "</DescriptionFilename>\n";
        string = string + "</SFWorldMeshObject>\n";
        string = string + "<SFWorldMeshObject>\n";
        string = string + "<Guid>\n";
        string = string + "<SFInteger Value=\"2\"/>\n";
        string = string + "</Guid>\n";
        string = string + "    <ResourceType>\n";
        string = string + "        <SFInteger Value=\"5\"/>\n";
        string = string + "    </ResourceType>\n";
        string = string + "<Position>\n";
        string = string + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        string = string + "</Position>\n";
        string = string + "<Rotation>\n";
        string = string + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        string = string + "</Rotation>\n";
        string = string + "<Scale>\n";
        string = string + "<SFFloat Value=\"1.0\"/>\n";
        string = string + "</Scale>\n";
        string = string + "<DescriptionFilename>\n";
        string = string + "<SFString Value=\"" + "terrain\\water_level_textured.xml\"/>\n";
        string = string + "</DescriptionFilename>\n";
        string = string + "</SFWorldMeshObject>\n";
        string = string + "</SFObjectSpace>\n";
        return string;
    }
}

