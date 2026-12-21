// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lti {
    private final nmk bhuc = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bhj(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhuc);
            NodeList nodeList = document.getElementsByTagName("SFWeaponMagnitudeModifier");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    dok dok2 = this.adk(nodeList.item(i));
                    if (dho.byz(dok2.xuz)) {
                        throw new acf("A weaponmagnitudemodifier for resource '" + dok2.getResourceName() + " already exists.");
                    }
                    dho.aaa(dok2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of weaponmagnitudemodifier " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dmm adj(Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("Node 'SFSkillName' has invalid value.");
        }
        node2 = lrq.aad("SFModifierValue", node);
        float f = lrq.aba(node2);
        if (f == 0.0f) {
            throw new aci("Node 'SFModifierValue' has invalid value.");
        }
        return new dmm(n, f);
    }

    private dok adk(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            String string = lrq.aay(node2);
            throw new aci("Node 'SFResourceName' has invalid value: '" + string + "'");
        }
        List list = lrq.aac("SFMagnitudeModifier", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFMagnitudeModifier' nodes found for resource '" + this.ResourceTree.dww(n) + "'");
        }
        dmm[] dmmArray = new dmm[list.size()];
        int n2 = dmmArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                dmmArray[i] = this.adj((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of magnitudemodifier " + i + " failed for resource '" + this.ResourceTree.dww(n) + "'", acf2);
            }
        }
        return new dok(n, dmmArray);
    }
}

