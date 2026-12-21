// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class mao {
    public static final hhc ly = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();
    private float lEV = 1.0f;

    public float cuQ() {
        return this.lEV;
    }

    public Map cuR() {
        try {
            String string = "xml-files/gamelogicinfo/weaponpropertylist.xml";
            return this.ss(string);
        }
        catch (iyg iyg2) {
            dkh.log("SFWeaponPropertyParser", iyg2);
            throw iyg2;
        }
    }

    public Map ss(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            fmy fmy2;
            float f2;
            Node node;
            Node node2 = jqv.i("SFWeaponReachFile", document);
            Map map2 = hsj.bwd();
            Node node3 = jqv.i("SFUnitPerMeter", node2);
            this.lEV = jqv.dL(node3);
            if (this.lEV <= 0.0f) {
                throw new fwd("Node 'SFUnitPerMeter' has invalid value.");
            }
            List list = jqv.h("SFMeleeWeapon", node2);
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                Node node4 = (Node)list.get(i2);
                node = jqv.f("SFResourceName", node4);
                int n3 = keo.es(node);
                if (n3 <= 0) {
                    throw new fwd("Node 'SFResourceName' has invalid value.");
                }
                node = jqv.f("SFWeaponAngle", node4);
                float f3 = jqv.dL(node);
                if (f3 <= 0.0f) {
                    throw new fwd("Node 'SFWeaponAngle' has invalid value.");
                }
                node = jqv.f("SFWeaponRank", node4);
                f2 = jqv.dL(node);
                if (f2 < 0.0f || f2 > 80.0f) {
                    throw new fwd("Node 'SFWeaponRank' has invalid value.");
                }
                node = jqv.f("SFWeaponReach", node4);
                float f4 = jqv.dL(node);
                if (f4 <= 0.0f) {
                    throw new fwd("Node 'SFWeaponReach' has invalid value.");
                }
                fmy2 = new fmy(n3, f3, f2, f4);
                map2.put(this.ResourceTree.getName(n3), fmy2);
            }
            List list2 = jqv.h("SFMageStaff", node2);
            int n4 = list2.size();
            for (n2 = 0; n2 < n4; ++n2) {
                node = (Node)list2.get(n2);
                Node node5 = jqv.f("SFResourceName", node);
                int n5 = keo.es(node5);
                if (n5 <= 0) {
                    throw new fwd("Node 'SFResourceName' has invalid value.");
                }
                node5 = jqv.f("SFWeaponRank", node);
                f2 = jqv.dL(node5);
                if (f2 < 0.0f || f2 > 80.0f) {
                    throw new fwd("Node 'SFWeaponRank' has invalid value.");
                }
                fmy fmy3 = new fmy(n5, f2);
                map2.put(this.ResourceTree.getName(n5), fmy3);
            }
            List list3 = jqv.h("SFRangedWeapon", node2);
            int n6 = list3.size();
            for (n4 = 0; n4 < n6; ++n4) {
                Node node6 = (Node)list3.get(n4);
                Node node7 = jqv.f("SFResourceName", node6);
                int n7 = keo.es(node7);
                if (n7 <= 0) {
                    throw new fwd("Node 'SFResourceName' has invalid value.");
                }
                node7 = jqv.f("SFWeaponRank", node6);
                float f5 = jqv.dL(node7);
                if (f5 < 0.0f || f5 > 80.0f) {
                    throw new fwd("Node 'SFWeaponRank' has invalid value.");
                }
                fmy2 = new fmy(n7, f5);
                map2.put(this.ResourceTree.getName(n7), fmy2);
            }
            return map2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }
}

