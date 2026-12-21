// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyz {
    public static final nmk bist = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private float bisu = 1.0f;

    public float qqa() {
        return this.bisu;
    }

    public Map qqb() {
        try {
            String string = "xml-files/gamelogicinfo/weaponpropertylist.xml";
            return this.bla(string);
        }
        catch (acf acf2) {
            nhv.aad("SFWeaponPropertyParser", acf2);
            throw acf2;
        }
    }

    public Map bla(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bist);
        try {
            dex dex2;
            float f;
            Node node;
            Node node2 = lrq.aad("SFWeaponReachFile", document);
            Map map2 = SFGamelogicInfo.scr();
            Node node3 = lrq.aad("SFUnitPerMeter", node2);
            this.bisu = lrq.aba(node3);
            if (this.bisu <= 0.0f) {
                throw new aci("Node 'SFUnitPerMeter' has invalid value.");
            }
            List list = lrq.aac("SFMeleeWeapon", node2);
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                Node node4 = (Node)list.get(i);
                node = lrq.aaa("SFResourceName", node4);
                int n2 = lxn.aix(node);
                if (n2 <= 0) {
                    throw new aci("Node 'SFResourceName' has invalid value.");
                }
                node = lrq.aaa("SFWeaponAngle", node4);
                float f2 = lrq.aba(node);
                if (f2 <= 0.0f) {
                    throw new aci("Node 'SFWeaponAngle' has invalid value.");
                }
                node = lrq.aaa("SFWeaponRank", node4);
                f = lrq.aba(node);
                if (f < 0.0f || f > 80.0f) {
                    throw new aci("Node 'SFWeaponRank' has invalid value.");
                }
                node = lrq.aaa("SFWeaponReach", node4);
                float f3 = lrq.aba(node);
                if (f3 <= 0.0f) {
                    throw new aci("Node 'SFWeaponReach' has invalid value.");
                }
                dex2 = new dex(n2, f2, f, f3);
                map2.put(this.ResourceTree.dww(n2), dex2);
            }
            List list2 = lrq.aac("SFMageStaff", node2);
            int n3 = list2.size();
            for (n = 0; n < n3; ++n) {
                node = (Node)list2.get(n);
                Node node5 = lrq.aaa("SFResourceName", node);
                int n4 = lxn.aix(node5);
                if (n4 <= 0) {
                    throw new aci("Node 'SFResourceName' has invalid value.");
                }
                node5 = lrq.aaa("SFWeaponRank", node);
                f = lrq.aba(node5);
                if (f < 0.0f || f > 80.0f) {
                    throw new aci("Node 'SFWeaponRank' has invalid value.");
                }
                dex dex3 = new dex(n4, f);
                map2.put(this.ResourceTree.dww(n4), dex3);
            }
            List list3 = lrq.aac("SFRangedWeapon", node2);
            int n5 = list3.size();
            for (n3 = 0; n3 < n5; ++n3) {
                Node node6 = (Node)list3.get(n3);
                Node node7 = lrq.aaa("SFResourceName", node6);
                int n6 = lxn.aix(node7);
                if (n6 <= 0) {
                    throw new aci("Node 'SFResourceName' has invalid value.");
                }
                node7 = lrq.aaa("SFWeaponRank", node6);
                float f4 = lrq.aba(node7);
                if (f4 < 0.0f || f4 > 80.0f) {
                    throw new aci("Node 'SFWeaponRank' has invalid value.");
                }
                dex2 = new dex(n6, f4);
                map2.put(this.ResourceTree.dww(n6), dex2);
            }
            return map2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }
}

