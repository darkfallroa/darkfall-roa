// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bpf {
    public static final hhc ly = new hhc(0, 1, 0);

    public void ej(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            NodeList nodeList = document.getElementsByTagName("SFThrowableWeaponInfo");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFThrowableWeaponInfoParser", "loadThrowableWeaponInfoMap() No 'SFThrowableWeaponInfo' nodes found.");
                return;
            }
            Map map2 = hsj.bwu();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                try {
                    su su2 = this.H(nodeList.item(i2));
                    if (map2.containsKey(su2.ResourceType)) {
                        throw new iyg("A throwableweaponifo for resource '" + su2.getResourceName() + "' already exists.");
                    }
                    map2.put(su2.ResourceType, su2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of throwableweaponifo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private su H(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i("SFAreaDuration", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFAreaDuration' has invalid value.");
        }
        List list = jqv.h("SFSubSkillName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFSubSkillName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                nArray[i2] = gwn.bJ((Node)list.get(i2));
                if (nArray[i2] > 0) continue;
                throw new fwd("Node '" + i2 + "' has invalid value.");
            }
            catch (iyg iyg2) {
                throw new iyg("SubSkillType " + i2 + " could not be parsed for resource '" + hsj.bvJ().getName(n2) + "'", iyg2);
            }
        }
        su su2 = new su();
        su2.ResourceType = n2;
        su2.Ox = f2;
        su2.Oy = nArray;
        return su2;
    }
}

