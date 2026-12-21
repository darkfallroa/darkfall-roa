// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class pxh {
    private lqo cbsw = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/terr/");
    private int cbsx = 32;
    pxg[] cbsy;

    public void ugl() {
        this.ugn();
    }

    public pxg[] ugm() {
        Object object;
        boolean bl;
        pxg[] pxgArray = null;
        if (!this.cbsw.exists() && !(bl = this.cbsw.mkdir())) {
            object = "Destination Dir [" + String.valueOf(this.cbsw) + "] does not exist!";
            assert (false) : object;
            System.out.println("Error: createTerrainXMLFiles() : " + (String)object);
        }
        Object object2 = null;
        object = null;
        ArrayList arrayList = ner.rzj();
        String[] stringArray = SFDarkfallConfig.bqaz;
        String[] stringArray2 = SFDarkfallConfig.bqba;
        int n = 100;
        for (int i = 0; i < this.cbsx; ++i) {
            for (int j = 0; j < this.cbsx; ++j) {
                object2 = stringArray[j] + stringArray2[i];
                object2 = ((String)object2).toLowerCase();
                object = SFDarkfallConfig.bqr((String)object2);
                ((SFVector3)object).x += 512.0f;
                ((SFVector3)object).z += 512.0f;
                object2 = (String)object2 + ".xml";
                pxg pxg2 = new pxg();
                pxg2.byo((String)object2);
                pxg2.alc((SFVector3)object);
                pxg2.eeb(n);
                arrayList.add(pxg2);
                ++n;
            }
        }
        pxgArray = arrayList.toArray(new pxg[arrayList.size()]);
        return pxgArray;
    }

    private void ugn() {
        Object object;
        int n;
        boolean bl;
        this.cbsw = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/border_tiles/");
        if (!this.cbsw.exists() && !(bl = this.cbsw.mkdir())) {
            String string = "Destination Dir [" + String.valueOf(this.cbsw) + "] does not exist!";
            assert (false) : string;
            System.out.println("Error: createTerrainXMLFiles() : " + string);
        }
        ArrayList arrayList = ner.rzj();
        int n2 = 1124;
        String string = null;
        string = "a01";
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.x -= 512.0f;
        sFVector3.z += 1536.0f;
        pxg pxg2 = new pxg();
        pxg2.byo("end_of_world_tile_nw_01.xml");
        pxg2.byp(pxg2.ugg());
        pxg2.alc(sFVector3);
        pxg2.eeb(n2);
        arrayList.add(pxg2);
        ++n2;
        string = "ff01";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.x += 1536.0f;
        sFVector3.z += 1536.0f;
        pxg2 = new pxg();
        pxg2.byo("end_of_world_tile_ne_01.xml");
        pxg2.byp(pxg2.ugg());
        pxg2.alc(sFVector3);
        pxg2.eeb(n2);
        arrayList.add(pxg2);
        ++n2;
        string = "ff32";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.x += 1536.0f;
        sFVector3.z -= 512.0f;
        pxg2 = new pxg();
        pxg2.byo("end_of_world_tile_se_01.xml");
        pxg2.byp(pxg2.ugg());
        pxg2.alc(sFVector3);
        pxg2.eeb(n2);
        arrayList.add(pxg2);
        ++n2;
        string = "a32";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.x -= 512.0f;
        sFVector3.z -= 512.0f;
        pxg2 = new pxg();
        pxg2.byo("end_of_world_tile_sw_01.xml");
        pxg2.byp(pxg2.ugg());
        pxg2.alc(sFVector3);
        pxg2.eeb(n2);
        arrayList.add(pxg2);
        ++n2;
        string = "a01";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.z += 1536.0f;
        sFVector3.x += 512.0f;
        int n3 = 32;
        for (n = 1; n <= n3; ++n) {
            object = Integer.toString(n);
            if (n < 10) {
                object = "0" + n;
            }
            pxg2 = new pxg();
            pxg2.byo("end_of_world_tile_n_" + (String)object);
            pxg2.alc(sFVector3);
            pxg2.eeb(n2);
            pxg2.byp("end_of_world_tile_n_01.xml");
            arrayList.add(pxg2);
            ++n2;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.x += 1024.0f;
        }
        string = "a32";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.z -= 512.0f;
        sFVector3.x += 512.0f;
        n3 = 32;
        for (n = 1; n <= n3; ++n) {
            object = Integer.toString(n);
            if (n < 10) {
                object = "0" + n;
            }
            pxg2 = new pxg();
            pxg2.byo("end_of_world_tile_s_" + (String)object);
            pxg2.alc(sFVector3);
            pxg2.eeb(n2);
            pxg2.byp("end_of_world_tile_s_01.xml");
            arrayList.add(pxg2);
            ++n2;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.x += 1024.0f;
        }
        string = "ff01";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.z += 512.0f;
        sFVector3.x += 1536.0f;
        n3 = 32;
        for (n = 1; n <= n3; ++n) {
            object = Integer.toString(n);
            if (n < 10) {
                object = "0" + n;
            }
            pxg2 = new pxg();
            pxg2.byo("end_of_world_tile_e_" + (String)object);
            pxg2.alc(sFVector3);
            pxg2.eeb(n2);
            pxg2.byp("end_of_world_tile_e_01.xml");
            arrayList.add(pxg2);
            ++n2;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.z -= 1024.0f;
        }
        string = "a01";
        sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.z += 512.0f;
        sFVector3.x -= 512.0f;
        n3 = 32;
        for (n = 1; n <= n3; ++n) {
            object = Integer.toString(n);
            if (n < 10) {
                object = "0" + n;
            }
            pxg2 = new pxg();
            pxg2.byo("end_of_world_tile_w_" + (String)object);
            pxg2.alc(sFVector3);
            pxg2.eeb(n2);
            pxg2.byp("end_of_world_tile_w_01.xml");
            arrayList.add(pxg2);
            ++n2;
            sFVector3 = new SFVector3(sFVector3);
            sFVector3.z -= 1024.0f;
        }
        this.aaa(arrayList.toArray(new pxg[arrayList.size()]), true);
    }

    private void aaa(pxg[] pxgArray) {
        this.aaa(pxgArray, false);
    }

    private void aaa(pxg[] pxgArray, boolean bl) {
        for (int i = 0; i < pxgArray.length; ++i) {
            Object object;
            pxg pxg2 = pxgArray[i];
            nhv.aav(0, this.getClass().getName(), "writeTerrainFiles() : Name is =" + pxg2.ugg());
            lqo lqo2 = null;
            lqo2 = new lqo(String.valueOf(this.cbsw) + "/" + pxg2.ugg());
            if (bl) {
                boolean bl2;
                object = new lqo(String.valueOf(this.cbsw) + "/" + lqq.bfj(pxg2.ugg()));
                if (!((File)object).exists() && !(bl2 = ((File)object).mkdir())) {
                    nhv.aav(0, this.getClass().getSimpleName(), "writeGenericSeaTerrainFiles() : Could not create dir ->" + String.valueOf(object));
                }
                lqo2 = new lqo(((File)object).getAbsolutePath() + "/" + pxg2.ugg());
            }
            object = null;
            object = pxg2.ugk() == null ? this.aaa("terrain_" + pxg2.ugg(), pxg2.ugh(), pxg2.ugj()) : this.aaa(pxg2.ugk(), pxg2.ugh(), pxg2.ugj());
            Document document = lrq.bfy((String)object);
            lrr.aaa(document, lqo2);
        }
    }

    private void aaa(pxg[] pxgArray, List list) {
        int n = 100;
        for (int i = 0; i < pxgArray.length; ++i) {
            boolean bl;
            pxg pxg2 = pxgArray[i];
            if (!list.contains(pxg2.ugg())) continue;
            nhv.aav(0, this.getClass().getName(), "writeTerrainFiles() : Name is =" + pxg2.ugg());
            lqo lqo2 = new lqo(String.valueOf(this.cbsw) + "/" + lqq.bfj(pxg2.ugg()));
            if (!lqo2.exists() && !(bl = lqo2.mkdir())) {
                nhv.aav(0, this.getClass().getSimpleName(), "writeGenericSeaTerrainFiles() : Could not create dir ->" + String.valueOf(lqo2));
            }
            lqo lqo3 = new lqo(lqo2.getAbsolutePath() + "/" + pxg2.ugg());
            String string = this.aaa(lqo3, pxg2.ugh(), n);
            Document document = lrq.bfy(string);
            lrr.aaa(document, lqo3);
        }
    }

    public int byq(String object) {
        object = (String)object + ".xml";
        if (this.cbsy == null) {
            this.cbsy = this.ugm();
        }
        for (pxg pxg2 : this.cbsy) {
            if (!pxg2.ugg().equals(object)) continue;
            return pxg2.ugj();
        }
        assert (false);
        return -1;
    }

    private String aaa(String string, SFVector3 sFVector3, int n) {
        Object object = "";
        object = (String)object + "<SFObjectSpace>\n";
        object = (String)object + "<ObjectSpaceGuid>\n";
        object = (String)object + "<SFInteger Value=\"" + Integer.toString(n) + "\"/>\n";
        object = (String)object + "</ObjectSpaceGuid>\n";
        object = (String)object + "<VersionInformation Major=\"0\" Minor=\"1\"/>\n";
        object = (String)object + "<ObjectSpaceName>\n";
        object = (String)object + "<SFString Value=\"" + string + "\"/>\n";
        object = (String)object + "</ObjectSpaceName>\n";
        object = (String)object + "<ObjectSpaceType>\n";
        object = (String)object + "<SFInteger Value=\"1\"/>\n";
        object = (String)object + "</ObjectSpaceType>\n";
        object = (String)object + "<SFWorldMeshObject>\n";
        object = (String)object + "<Guid>\n";
        object = (String)object + "<SFInteger Value=\"1\"/>\n";
        object = (String)object + "</Guid>\n";
        object = (String)object + "    <ResourceType>\n";
        object = (String)object + "        <SFInteger Value=\"24\"/>\n";
        object = (String)object + "    </ResourceType>\n";
        object = (String)object + "<Position>\n";
        object = (String)object + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        object = (String)object + "</Position>\n";
        object = (String)object + "<Rotation>\n";
        object = (String)object + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        object = (String)object + "</Rotation>\n";
        object = (String)object + "<Scale>\n";
        object = (String)object + "<SFFloat Value=\"1.0\"/>\n";
        object = (String)object + "</Scale>\n";
        object = (String)object + "<DescriptionFilename>\n";
        object = (String)object + "<SFString Value=\"terrain/" + string + "\"/>\n";
        object = (String)object + "</DescriptionFilename>\n";
        object = (String)object + "</SFWorldMeshObject>\n";
        object = (String)object + "</SFObjectSpace>\n";
        return object;
    }

    private String aaa(lqo lqo2, SFVector3 sFVector3, int n) {
        Object object = "";
        String string = lqo2.getName().substring(0, lqo2.getName().lastIndexOf("."));
        object = (String)object + "<SFObjectSpace>\n";
        object = (String)object + "<ObjectSpaceGuid>\n";
        object = (String)object + "<SFInteger Value=\"" + Integer.toString(n) + "\"/>\n";
        object = (String)object + "</ObjectSpaceGuid>\n";
        object = (String)object + "<VersionInformation Major=\"0\" Minor=\"1\"/>\n";
        object = (String)object + "<ObjectSpaceName>\n";
        object = (String)object + "<SFString Value=\"" + string + "(SEA)\"/>\n";
        object = (String)object + "</ObjectSpaceName>\n";
        object = (String)object + "<ObjectSpaceType>\n";
        object = (String)object + "<SFInteger Value=\"1\"/>\n";
        object = (String)object + "</ObjectSpaceType>\n";
        object = (String)object + "<SFWorldMeshObject>\n";
        object = (String)object + "<Guid>\n";
        object = (String)object + "<SFInteger Value=\"1\"/>\n";
        object = (String)object + "</Guid>\n";
        object = (String)object + "    <ResourceType>\n";
        object = (String)object + "        <SFInteger Value=\"24\"/>\n";
        object = (String)object + "    </ResourceType>\n";
        object = (String)object + "<Position>\n";
        object = (String)object + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        object = (String)object + "</Position>\n";
        object = (String)object + "<Rotation>\n";
        object = (String)object + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        object = (String)object + "</Rotation>\n";
        object = (String)object + "<Scale>\n";
        object = (String)object + "<SFFloat Value=\"1.0\"/>\n";
        object = (String)object + "</Scale>\n";
        object = (String)object + "<DescriptionFilename>\n";
        object = (String)object + "<SFString Value=\"terrain\\underwater_tile_01.xml\"/>\n";
        object = (String)object + "</DescriptionFilename>\n";
        object = (String)object + "</SFWorldMeshObject>\n";
        object = (String)object + "<SFWorldMeshObject>\n";
        object = (String)object + "<Guid>\n";
        object = (String)object + "<SFInteger Value=\"2\"/>\n";
        object = (String)object + "</Guid>\n";
        object = (String)object + "    <ResourceType>\n";
        object = (String)object + "        <SFInteger Value=\"5\"/>\n";
        object = (String)object + "    </ResourceType>\n";
        object = (String)object + "<Position>\n";
        object = (String)object + "<SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>\n";
        object = (String)object + "</Position>\n";
        object = (String)object + "<Rotation>\n";
        object = (String)object + "<SFVector3 X=\"0.0\" Y=\"0.0\" Z=\"0.0\"/>\n";
        object = (String)object + "</Rotation>\n";
        object = (String)object + "<Scale>\n";
        object = (String)object + "<SFFloat Value=\"1.0\"/>\n";
        object = (String)object + "</Scale>\n";
        object = (String)object + "<DescriptionFilename>\n";
        object = (String)object + "<SFString Value=\"terrain\\water_level_textured.xml\"/>\n";
        object = (String)object + "</DescriptionFilename>\n";
        object = (String)object + "</SFWorldMeshObject>\n";
        object = (String)object + "</SFObjectSpace>\n";
        return object;
    }
}

