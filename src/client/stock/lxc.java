// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxc {
    public static final nmk bijw = new nmk(0, 1, 0);
    private SFListItemTree caw = SFGamelogicInfo.sbv();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bjp(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijw);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("HostileLiquid", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = SFGamelogicInfo.seh();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    ddy ddy2 = this.ahv((Node)list.get(i));
                    if (map2.containsKey(ddy2.uaj)) {
                        throw new aco("A hostileliquidinfo for resource '" + ddy2.getResourceName() + "' already exists.");
                    }
                    map2.put(ddy2.uaj, ddy2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private ddy ahv(Node node) {
        assert (node != null);
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "DamageMagnitude");
        if (f >= 0.0f) {
            throw new aci("Attribute 'DamageMagnitude' has invalid value.");
        }
        String string2 = lrq.aaa(node, "EffectName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'EffectName' has invalid value.");
        }
        int n2 = this.caw.arm(string2);
        if (n2 <= 0) {
            throw new aci("EffectName '" + string2 + "' is invalid.");
        }
        String string3 = lrq.aaa(node, "SpecialEffectName");
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Attribute 'SpecialEffectName' has invalid value.");
        }
        int n3 = SFSpecialEffectConstants.ago(string3);
        if (n3 <= 0) {
            throw new aci("SpecialEffectName '" + string3 + "' is invalid.");
        }
        return new ddy(n, f, n2, n3);
    }
}

