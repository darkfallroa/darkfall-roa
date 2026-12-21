// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lvi {
    private nmk hlo = new nmk(0, 1);
    private final String bigi = "Could not parse Node = ";

    public void qoa() {
        String string = "xml-files/zones/" + SFDarkfallConfig.bpkr;
        Document document = null;
        Map map2 = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            // empty catch block
        }
        try {
            map2 = this.aai(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
        ahe.dhd.clear();
        ahe.dhd.putAll(map2);
    }

    private Map aai(Document document, String string) {
        Map map2 = ner.rzk();
        Node node = lrq.aaa("SFZoneFile", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFZONE_FILE [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        String string2 = "ZoneList";
        Node node22 = lrq.aaa(string2, node);
        if (node22 == null) {
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        string2 = "Zone";
        List list = lrq.aac(string2, node22);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        cgb cgb2 = null;
        for (Node node22 : list) {
            if (node22 != null) {
                cgb2 = this.ago(node22);
            }
            if (cgb2 == null) continue;
            map2.put(cgb2.fuy(), cgb2);
        }
        return map2;
    }

    private cgb ago(Node node) {
        cgb cgb2 = new cgb();
        cgb2.amg(lrq.aag(node, "Name"));
        String string = "LevelList";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        string = "Level";
        List list = lrq.aac(string, node2);
        ArrayList arrayList = ner.rzj();
        for (Node node3 : list) {
            NamedNodeMap namedNodeMap = node3.getAttributes();
            Node node4 = namedNodeMap.getNamedItem("Filename");
            String string2 = node4.getNodeValue();
            node4 = namedNodeMap.getNamedItem("LevelID");
            int n = -1;
            if (node4 != null) {
                n = Integer.parseInt(node4.getNodeValue());
            }
            SFVector3 sFVector3 = new SFVector3();
            SFVector3 sFVector32 = new SFVector3();
            node4 = namedNodeMap.getNamedItem("MinBBoxX");
            if (node4 != null) {
                sFVector3.x = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MinBBoxY")) != null) {
                sFVector3.y = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MinBBoxZ")) != null) {
                sFVector3.z = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxX")) != null) {
                sFVector32.x = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxY")) != null) {
                sFVector32.y = Float.parseFloat(node4.getNodeValue());
            }
            if ((node4 = namedNodeMap.getNamedItem("MaxBBoxZ")) != null) {
                sFVector32.z = Float.parseFloat(node4.getNodeValue());
            }
            cfp cfp2 = new cfp(string2, n);
            if (!sFVector32.isAbsoluteZero() && !sFVector3.isAbsoluteZero()) {
                cfo cfo2 = new cfo();
                cfo2.osx = sFVector3.x;
                cfo2.osy = sFVector3.y;
                cfo2.osz = sFVector3.z;
                cfo2.ota = sFVector32.x;
                cfo2.otb = sFVector32.y;
                cfo2.otc = sFVector32.z;
                cfp2.aaa(cfo2);
            } else assert (false);
            arrayList.add(cfp2);
        }
        cgb2.ach(arrayList);
        return cgb2;
    }
}

