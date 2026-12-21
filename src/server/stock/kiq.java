// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class kiq {
    private static final String ksT = "SFTrackFlagInfo";
    private static final String ksU = "SFTrackFlagExtensionsXMLName";
    private static final String ksV = "SFSpawnSFX";
    public static final hhc ly = new hhc(0, 1, 0);

    public void qm(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(ksT);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwS();
            ciw ciw2 = null;
            Object var6_7 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                ciw2 = null;
                try {
                    ciw2 = this.ew(nodeList.item(i2));
                    if (map2.containsKey(ciw2.aeo())) {
                        throw new iyg("A trackflaginfo with ResourceName='" + ciw2.aep() + "' already exists.");
                    }
                    map2.put(ciw2.aeo(), ciw2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (ciw2 != null) {
                        throw new iyg("Parsing of TrackFlagInfo With ResourceName'" + ciw2.aep() + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of TrackFlagInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private ciw ew(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        int n2 = hsj.bvJ().getType(string);
        if (n2 < 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i(ksU, node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFTrackFlagExtensionsXMLName' has invalid value.");
        }
        node2 = jqv.i(ksV, node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFSpawnSFX' has invalid value.");
        }
        int n3 = lut.Q(string3);
        if (n3 < 0) {
            throw new fwd("Node 'SFSpawnSFX' has invalid value. Type not existing.");
        }
        ciw ciw2 = new ciw();
        ciw2.ly(n2);
        ciw2.fl(string2);
        ciw2.lz(n3);
        return ciw2;
    }
}

