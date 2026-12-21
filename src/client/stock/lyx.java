// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class lyx {
    private static final String birg = "SFTrackFlagInfo";
    private static final String birh = "SFTrackFlagExtensionsXMLName";
    private static final String biri = "SFSpawnSFX";
    public static final nmk birj = new nmk(0, 1, 0);

    public void bky(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, birj);
        try {
            NodeList nodeList = document.getElementsByTagName(birg);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sex();
            cxy cxy2 = null;
            Object var6_7 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                cxy2 = null;
                try {
                    cxy2 = this.amb(nodeList.item(i));
                    if (map2.containsKey(cxy2.hpi())) {
                        throw new acf("A trackflaginfo with ResourceName='" + cxy2.hpj() + "' already exists.");
                    }
                    map2.put(cxy2.hpi(), cxy2);
                    continue;
                }
                catch (acf acf2) {
                    if (cxy2 != null) {
                        throw new acf("Parsing of TrackFlagInfo With ResourceName'" + cxy2.hpj() + "' failed.", acf2);
                    }
                    throw new acf("Parsing of TrackFlagInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cxy amb(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (n < 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad(birh, node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFTrackFlagExtensionsXMLName' has invalid value.");
        }
        node2 = lrq.aad(biri, node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFSpawnSFX' has invalid value.");
        }
        int n2 = SFSpecialEffectConstants.ago(string3);
        if (n2 < 0) {
            throw new aci("Node 'SFSpawnSFX' has invalid value. Type not existing.");
        }
        cxy cxy2 = new cxy();
        cxy2.blo(n);
        cxy2.apd(string2);
        cxy2.blp(n2);
        return cxy2;
    }
}

