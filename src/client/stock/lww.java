// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lww {
    public static final nmk bijg = new nmk(0, 1, 0);

    public void qoa() {
        String string = "xml-files/gamelogicinfo/attachpoints.xml";
        Document document = lrq.bfw(string);
        lrq.aaa(document, bijg);
        try {
            Node node = lrq.aad("SFAttachpointFile", document);
            List list = lrq.aac("SFAttachPointSet", node);
            if (list.isEmpty()) {
                nhv.aav(3, "SFAttachPointFileParser", "parseFile() No 'SFAttachPointSet' nodes found.");
                return;
            }
            SFGamelogicInfo.scq().clear();
            Node node22 = null;
            String string2 = null;
            for (Node node22 : list) {
                Node node3 = lrq.aad("DescriptionFilename", node22);
                string2 = lrq.aay(node3);
                if (string2 == null || string2.trim().equals("")) {
                    throw new aci("Node 'DescriptionFilename' has invalid value.");
                }
                List list2 = lrq.aac("SFAttachPoint", node22);
                if (list2.isEmpty()) {
                    throw new aci("No 'SFAttachPoint' nodes found for descriptionfile '" + string2 + "'");
                }
                Map map2 = afl.acb(string2);
                if (map2 != null) {
                    throw new acf("AttachPointMap already mapped to descriptionfile '" + string2 + "'");
                }
                map2 = ner.rzk();
                afl.aaa(string2, map2);
                afk afk2 = null;
                int n = list2.size();
                for (int i = 0; i < n; ++i) {
                    try {
                        afk2 = this.ahj((Node)list2.get(i));
                        if (map2.containsKey(afk2.getName())) {
                            throw new acf("AttachPoint '" + afk2.getName() + "' is already added.");
                        }
                        map2.put(afk2.getName(), afk2);
                        continue;
                    }
                    catch (Exception exception) {
                        throw new acf("Parsing of attachpointnode " + i + " for descriptionfilename " + string2 + " failed.", exception);
                    }
                }
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    public afk ahj(Node node) {
        int n = 0;
        String string = null;
        String string2 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        SFVector3 sFVector33 = null;
        Node node2 = null;
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("SFAttachPointType")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFAttachPointName")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFFrameName")) {
                string2 = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFTranslation")) {
                sFVector3 = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("SFRotation")) {
                sFVector32 = lrq.abh(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFScale")) continue;
            sFVector33 = lrq.abh(node2);
        }
        if (string == null || string.trim().isEmpty()) {
            throw new aci("Node 'SFAttachPointName' has invalid value.");
        }
        if (string2 == null || string2.trim().isEmpty()) {
            throw new aci("Node 'SFFrameName' has invalid value.");
        }
        if (sFVector3 == null) {
            throw new aci("Node 'SFTranslation' has invalid value.");
        }
        if (sFVector32 == null) {
            throw new aci("Node 'SFRotation' has invalid value.");
        }
        afk afk2 = new afk();
        afk2.acp(n);
        afk2.setName(string);
        afk2.aby(string2);
        afk2.aas(sFVector3);
        afk2.setRotation(sFVector32);
        afk2.setScale(lww.aaf(sFVector33, string));
        return afk2;
    }

    public static SFVector3 aaf(SFVector3 sFVector3, String string) {
        if (sFVector3 == null) {
            return null;
        }
        float[] fArray = new float[]{sFVector3.getX(), sFVector3.getY(), sFVector3.getZ()};
        for (int i = 0; i < fArray.length; ++i) {
            if (!Float.isNaN(fArray[i]) && !Float.isInfinite(fArray[i]) && !(fArray[i] <= 0.0f)) continue;
            nhv.aav(5, "SFAttachPointFileParser", "validScaleOrNull() Ignoring invalid 'SFScale' " + String.valueOf(sFVector3) + " on attachpoint '" + string + "'.");
            return null;
        }
        float f = 0.001f * fArray[0];
        if (Math.abs(fArray[1] - fArray[0]) <= f && Math.abs(fArray[2] - fArray[0]) <= f) {
            return sFVector3;
        }
        float f2 = 0.001f * fArray[1];
        if (Math.abs(fArray[2] - fArray[1]) > f2) {
            nhv.aav(5, "SFAttachPointFileParser", "validScaleOrNull() Ignoring 'SFScale' " + String.valueOf(sFVector3) + " on attachpoint '" + string + "': Y (length) and Z (depth) must be equal; only X (width) may differ.");
            return null;
        }
        return sFVector3;
    }
}

