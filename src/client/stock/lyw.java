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

public class lyw {
    public static final nmk birf = new nmk(0, 1, 0);

    public void bkx(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, birf);
            NodeList nodeList = document.getElementsByTagName("SFThrowableWeaponInfo");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFThrowableWeaponInfoParser", "loadThrowableWeaponInfoMap() No 'SFThrowableWeaponInfo' nodes found.");
                return;
            }
            Map map2 = SFGamelogicInfo.sdj();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    doh doh2 = this.ama(nodeList.item(i));
                    if (map2.containsKey(doh2.ResourceType)) {
                        throw new acf("A throwableweaponifo for resource '" + doh2.getResourceName() + "' already exists.");
                    }
                    map2.put(doh2.ResourceType, doh2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of throwableweaponifo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private doh ama(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad("SFAreaDuration", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFAreaDuration' has invalid value.");
        }
        List list = lrq.aac("SFSubSkillName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFSubSkillName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                nArray[i] = lyt.alm((Node)list.get(i));
                if (nArray[i] > 0) continue;
                throw new aci("Node '" + i + "' has invalid value.");
            }
            catch (acf acf2) {
                throw new acf("SubSkillType " + i + " could not be parsed for resource '" + SFGamelogicInfo.sby().dww(n) + "'", acf2);
            }
        }
        doh doh2 = new doh();
        doh2.ResourceType = n;
        doh2.xub = f;
        doh2.xuc = nArray;
        return doh2;
    }
}

