// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

public class gla {
    private static final String hrR = "Attack";
    private static final String hrS = "EffectName";
    private static final String hrT = "GlobalRateOfFire";
    private static final String hrU = "Magnitude";
    private static final hhc ly = new hhc(0, 0, 1);
    private static final String cbx = "Race";
    private static final String hrV = "Radius";
    private static final String hrW = "RateOfFire";
    private static final String hrX = "SFGuardTowerInfo";
    private static final String hrY = "SFXName";
    private static final String TYPE = "TowerType";
    private static final String hrZ = "WeaponsAndSpellsAttacks";

    public void kC(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(hrX);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwB();
            elt elt2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                elt2 = null;
                try {
                    elt2 = this.bC(nodeList.item(i2));
                    string2 = elt2.aEp();
                    if (map2.containsKey(new Integer(elt2.aEq()))) {
                        throw new iyg("A GuardTower with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(elt2.aEq()), elt2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (elt2 != null && string2 != null) {
                        throw new iyg("Parsing of GuardTower With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of GuardTower " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private float c(Node node, String string, boolean bl2) {
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            if (bl2) {
                throw new fwd("Node '" + string + "' does not exist.");
            }
            return 0.0f;
        }
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            if (bl2) {
                throw new fwd("Invalid Node Value: " + f2);
            }
            f2 = 0.0f;
        }
        return f2;
    }

    private String d(Node node, String string, boolean bl2) {
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            if (bl2) {
                throw new fwd("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = jqv.dJ(node2);
        if ((string2 == null || string2.trim().equals("")) && bl2) {
            throw new fwd("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private elt bC(Node node) {
        String string = this.d(node, "SFResourceName", true);
        int n2 = hsj.bvJ().getType(string);
        elt elt2 = new elt();
        elt2.qH(n2);
        String string2 = this.d(node, cbx, true);
        int n3 = hsj.bvJ().getType(string2);
        elt2.setRace(n3);
        string2 = this.d(node, TYPE, true);
        if (SFAIGuardTowerInfo$SFGuardTowerTypes.CITY.name().equalsIgnoreCase(string2)) {
            elt2.a(SFAIGuardTowerInfo$SFGuardTowerTypes.CITY);
        } else if (SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.name().equalsIgnoreCase(string2)) {
            elt2.a(SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN);
        } else {
            throw new fwd("Invalid Node Value: " + string2);
        }
        elt2.setRadius(this.c(node, hrV, true));
        float f2 = this.c(node, hrT, true);
        elt2.fF(f2);
        Node node2 = jqv.f(hrZ, node);
        List list = jqv.h(hrR, node2);
        for (Node node3 : list) {
            String string3 = this.d(node3, hrS, true);
            String string4 = this.d(node3, hrY, true);
            float f3 = this.c(node3, hrU, true);
            float f4 = this.c(node3, hrW, false);
            f4 = f4 == 0.0f ? f2 : f4;
            ibk ibk2 = new ibk(string3, string4, f3, f4);
            elt2.a(ibk2);
        }
        return elt2;
    }
}

