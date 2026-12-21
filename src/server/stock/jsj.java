// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class jsj {
    private final hhc ly = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();

    public void pO(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SFWeaponMagnitudeModifier");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    eqt eqt2 = this.ee(nodeList.item(i2));
                    if (lji.Lm(eqt2.ResourceType)) {
                        throw new iyg("A weaponmagnitudemodifier for resource '" + eqt2.getResourceName() + " already exists.");
                    }
                    lji.a(eqt2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of weaponmagnitudemodifier " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private kzx ed(Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFSkillName' has invalid value.");
        }
        node2 = jqv.i("SFModifierValue", node);
        float f2 = jqv.dL(node2);
        if (f2 == 0.0f) {
            throw new fwd("Node 'SFModifierValue' has invalid value.");
        }
        return new kzx(n2, f2);
    }

    private eqt ee(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            String string = jqv.dJ(node2);
            throw new fwd("Node 'SFResourceName' has invalid value: '" + string + "'");
        }
        List list = jqv.h("SFMagnitudeModifier", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFMagnitudeModifier' nodes found for resource '" + this.ResourceTree.getName(n2) + "'");
        }
        kzx[] kzxArray = new kzx[list.size()];
        int n3 = kzxArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                kzxArray[i2] = this.ed((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of magnitudemodifier " + i2 + " failed for resource '" + this.ResourceTree.getName(n2) + "'", iyg2);
            }
        }
        return new eqt(n2, kzxArray);
    }
}

