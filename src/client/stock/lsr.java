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
import spenefett.util.SFListItemTree;

public class lsr {
    public static final nmk bhta = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bgv(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bhta);
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sef();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    Node node = nodeList.item(i);
                    String string2 = lrq.aaa(node, "ResourceName");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Attribute 'ResourceName' has invalid value.");
                    }
                    int n2 = this.ResourceTree.arm(string2);
                    if (n2 <= 0) {
                        throw new aci("ResourceName '" + string2 + "' is invalid.");
                    }
                    String string3 = lrq.aaa(node, "SpecialEffectName");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new aci("Attribute 'SpecialEffectName' has invalid value for resource'" + string2 + "'");
                    }
                    int n3 = SFSpecialEffectConstants.ago(string3);
                    if (n3 <= 0) {
                        throw new aci("SpecialEffectName '" + string3 + "' is invalid for resource'" + string2 + "'");
                    }
                    if (map2.containsKey(n2)) {
                        throw new aco("A mapping for resource '" + string2 + "' already exists in the ResourceToSpecialEffectMap.");
                    }
                    map2.put(n2, n3);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of mappingnode " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }
}

